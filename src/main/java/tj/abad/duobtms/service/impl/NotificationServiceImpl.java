package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.Notification;
import tj.abad.duobtms.database.model.NotificationType;
import tj.abad.duobtms.database.projection.ClientPhonePrivatedProjection;
import tj.abad.duobtms.database.projection.ClientPhoneProjection;
import tj.abad.duobtms.database.projection.NotificationPrivatedResponse;
import tj.abad.duobtms.database.repository.CargoRepository;
import tj.abad.duobtms.database.repository.ClientRepository;
import tj.abad.duobtms.database.repository.EmployeeRepository;
import tj.abad.duobtms.database.repository.NotificationRepository;
import tj.abad.duobtms.database.specification.NotificationSpecification;
import tj.abad.duobtms.mapper.NotificationMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.request.NotificationRequest;
import tj.abad.duobtms.response.NotificationResponse;
import tj.abad.duobtms.service.NotificationService;
import tj.abad.duobtms.service.SmsService;
import tj.abad.duobtms.utils.SessionUtils;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

@Slf4j
@RequiredArgsConstructor
@Service
public class NotificationServiceImpl implements NotificationService {

    private final LocalTime timeGenerate = LocalTime.of(17, 0, 0);
    private final NotificationRepository repository;
    private final ClientRepository clientRepository;
    private final EmployeeRepository employeeRepository;
    private final CargoRepository cargoRepository;
    private final NotificationMapper mapper;

    private final SmsService smsService;

    @Override
    public Page<NotificationPrivatedResponse> getAllForAdmin(GetAllRequestParams requestParams) {
        var startDate = LocalDateTime.of(LocalDate.parse(requestParams.getStartDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd"))
                , LocalTime.of(00, 00));
        var endDate = LocalDateTime.of(LocalDate.parse(requestParams.getEndDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd"))
                , LocalTime.of(23, 59));
        return repository.findDistinctByCreatedDateBetween(startDate, endDate, PageRequest.of(requestParams.getPage() - 1, requestParams.getSize()));
    }

    @Override
    public Page<NotificationResponse> getAllByClientId(GetAllRequestParams requestParams, Long clientId) {
        return repository.findAll(NotificationSpecification.findByRequestParams(requestParams, clientId), requestParams.page())
                .map(mapper::toResponse);
    }

    @Scheduled(cron = "0 0 17 * * *")
    @Override
    public void cargoArrival() {
        var sender = SessionUtils.currentEmployee();
        if (sender == null) {
            sender = employeeRepository.findFirstWithRoleAdmin();
        }
        var start = LocalDateTime.of(LocalDate.now().minusDays(1), timeGenerate);
        var end = LocalDateTime.of(LocalDate.now(), timeGenerate);
        var clients = cargoRepository.findAllByArrivalDateBetween(start, end);
        for (ClientPhoneProjection client : clients) {
            var message = "Уважаемый " + client.getName() + " завтра у Вас заканчивается срок бесплатного хранения Ваших грузов. ("  + client.getCargoQty() + "  место)";

            var notification = Notification.notificationBuilder()
                    .sender(sender)
                    .receiverId(client.getId())
                    .phoneNumber(client.getPhoneNumber())
                    .type(NotificationType.ARRIVAL_CARGO)
                    .receiverCode(client.getCode())
                    .createdDate(end)
                    .message(message)
                    .build();
            try {
                boolean sent = smsService.send(client.getPhoneNumber(), message);
                notification.setReceived(sent);
            } catch (Exception exception) {
                log.error("Message not received");
                notification.setReceived(false);
            }
            repository.save(notification);
        }
    }

    @Scheduled(cron = "0 0 17 * * *")
    @Override
    public void expiredCargoStorage() {

        var start = LocalDateTime.of(LocalDate.now().minusDays(1), timeGenerate);
        var end = LocalDateTime.of(LocalDate.now(), timeGenerate);

        var sender = SessionUtils.currentEmployee();
        if (sender == null) {
            sender = employeeRepository.findFirstWithRoleAdmin();
            start = LocalDateTime.of(LocalDate.now().minusMonths(5), timeGenerate);
        }
        var clients = cargoRepository.findAllByExpiredDate(start, end);
        for (ClientPhoneProjection client : clients) {
            var message = "Уважаемый " + client.getName() + " прибыли Ваши грузы. ("  + client.getCargoQty() + "  место)";

            var notification = Notification.notificationBuilder()
                    .sender(sender)
                    .receiverId(client.getId())
                    .phoneNumber(client.getPhoneNumber())
                    .type(NotificationType.STORAGE_EXPIRED)
                    .receiverCode(client.getCode())
                    .message(message)
                    .createdDate(end)
                    .build();
            try {
                boolean sent = smsService.send(client.getPhoneNumber(), message);
                notification.setReceived(sent);
            } catch (Exception exception) {
                log.error("Message not received");
                notification.setReceived(false);
            }
            repository.save(notification);
        }
    }

    @Override
    public void privatedMessage(NotificationRequest request) {
        var sender = SessionUtils.currentEmployee();
        var clients = clientRepository.findBy(ClientPhonePrivatedProjection.class);
        for (ClientPhonePrivatedProjection client : clients) {
            var notification = Notification.notificationBuilder()
                    .sender(sender)
                    .receiverId(client.getId())
                    .phoneNumber(client.getPhoneNumber())
                    .type(NotificationType.CUSTOM_MESSAGE)
                    .receiverCode(client.getCode())
                    .message(request.getMessage())
                    .createdDate(LocalDateTime.of(LocalDate.now(), timeGenerate))
                    .build();
            try {
                boolean sent = smsService.send(client.getPhoneNumber(), request.getMessage());
                notification.setReceived(sent);
            } catch (Exception exception) {
                log.error("Message not received");
                notification.setReceived(false);
            }
            repository.save(notification);
        }
    }

}
