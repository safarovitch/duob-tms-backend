package tj.abad.duobtms.service.impl;

import com.github.mikesafonov.smpp.core.dto.Message;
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

import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@RequiredArgsConstructor
@Service
public class NotificationServiceImpl implements NotificationService {

    private static final String COMPANY_NAME = "DUOB-TMS";
    private final LocalTime timeGenerate = LocalTime.of(18, 0, 0);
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

    @Scheduled(cron = "0 30 18 * * *")
    @Override
    public void cargoArrival() {
        var sender = SessionUtils.currentEmployee();
        if (sender == null) {
            sender = employeeRepository.findFirstWithRoleAdmin();
        }
        var start = LocalDateTime.of(LocalDate.now().minusDays(1), timeGenerate);
        var end = LocalDateTime.of(LocalDate.now(), timeGenerate);
        var clients = cargoRepository.findAllByArrivalDateBetween(start, end);
        List<Notification> notifications = new ArrayList<>();

        for (ClientPhoneProjection client : clients) {
            var textMessage = "Уважаемый " + client.getCode() + " прибыли Ваши грузы. (" + client.getCargoQty() + "  место)";
            var messageId = String.format("%s-%d", client.getCode(), end.toEpochSecond(ZoneOffset.UTC));

            var notification = Notification.notificationBuilder()
                    .sender(sender)
                    .receiverId(client.getId())
                    .phoneNumber(client.getPhoneNumber())
                    .type(NotificationType.ARRIVAL_CARGO)
                    .receiverCode(client.getCode())
                    .createdDate(end)
                    .messageId(messageId)
                    .message(textMessage)
                    .build();

            var message = Message
                    .datagram(textMessage)
                    .messageId(messageId)
                    .from(COMPANY_NAME)
                    .to(client.getPhoneNumber())
                    .build();
            boolean sent = smsService.send(message);
            notification.setReceived(sent);

            notifications.add(notification);

        }
        if (!notifications.isEmpty()) repository.saveAll(notifications);
    }

    @Scheduled(cron = "0 0 18 * * *")
    @Override
    public void expiredCargoStorage() {

        var startOneDay = LocalDateTime.of(LocalDate.now().minusDays(1), timeGenerate);
        var endOneDay = LocalDateTime.of(LocalDate.now(), timeGenerate);

        var startTwoDay = LocalDateTime.of(LocalDate.now().minusDays(2), timeGenerate);
        var endTwoDay = LocalDateTime.of(LocalDate.now().minusDays(1), timeGenerate);

        var startThreeDay = LocalDateTime.of(LocalDate.now().minusDays(3), timeGenerate);
        var endThreeDay = LocalDateTime.of(LocalDate.now().minusDays(2), timeGenerate);

        var startPaidDay = LocalDateTime.of(LocalDate.now(), timeGenerate);
        var endPaidDay = LocalDateTime.of(LocalDate.now().plusDays(1), timeGenerate);

        var sender = SessionUtils.currentEmployee();
        if (sender == null) {
            sender = employeeRepository.findFirstWithRoleAdmin();
        }

        var oneDayClients = cargoRepository.findAllByExpiredDate(startOneDay, endOneDay);
        var twoDayClients = cargoRepository.findAllByExpiredDate(startTwoDay, endTwoDay);
        var threeDayClients = cargoRepository.findAllByExpiredDate(startThreeDay, endThreeDay);
        var paidDayClients = cargoRepository.findAllByExpiredDate(startPaidDay, endPaidDay);

        List<Notification> notifications = new ArrayList<>();


        for (ClientPhoneProjection client : oneDayClients) {
            var text = "Уважаемый " + client.getName() + " через день у Вас истекает срок бесплатного хранения ваших грузов(" + client.getCargoQty() + "  место)";
            var messageId = String.format("%s-%d", client.getCode(), endOneDay.toEpochSecond(ZoneOffset.UTC));
            var notification = Notification.notificationBuilder()
                    .sender(sender)
                    .receiverId(client.getId())
                    .phoneNumber(client.getPhoneNumber())
                    .type(NotificationType.STORAGE_EXPIRED)
                    .receiverCode(client.getCode())
                    .message(text)
                    .messageId(messageId)
                    .createdDate(endOneDay)
                    .build();

            var message = Message
                    .datagram(text)
                    .messageId(messageId)
                    .from(COMPANY_NAME)
                    .to(client.getPhoneNumber())
                    .build();
            boolean sent = smsService.send(message);
            notification.setReceived(sent);
            notifications.add(notification);

        }

        for (ClientPhoneProjection client : twoDayClients) {
            var text = "Уважаемый " + client.getName() + " через два дня у Вас истекает срок бесплатного хранения ваших грузов(" + client.getCargoQty() + "  место)";
            var messageId = String.format("%s-%d", client.getCode(), endTwoDay.toEpochSecond(ZoneOffset.UTC));
            var notification = Notification.notificationBuilder()
                    .sender(sender)
                    .receiverId(client.getId())
                    .phoneNumber(client.getPhoneNumber())
                    .type(NotificationType.STORAGE_EXPIRED)
                    .receiverCode(client.getCode())
                    .message(text)
                    .messageId(messageId)
                    .createdDate(LocalDateTime.now())
                    .build();

            var message = Message
                    .datagram(text)
                    .messageId(messageId)
                    .from(COMPANY_NAME)
                    .to(client.getPhoneNumber())
                    .build();
            boolean sent = smsService.send(message);
            notification.setReceived(sent);
            notifications.add(notification);
        }

        for (ClientPhoneProjection client : threeDayClients) {
            var text = "Уважаемый " + client.getName() + " через три дня у Вас истекает срок бесплатного хранения ваших грузов(" + client.getCargoQty() + "  место)";
            var messageId = String.format("%s-%d", client.getCode(), endThreeDay.toEpochSecond(ZoneOffset.UTC));
            var notification = Notification.notificationBuilder()
                    .sender(sender)
                    .receiverId(client.getId())
                    .phoneNumber(client.getPhoneNumber())
                    .type(NotificationType.STORAGE_EXPIRED)
                    .receiverCode(client.getCode())
                    .message(text)
                    .messageId(messageId)
                    .createdDate(LocalDateTime.now())
                    .build();

            var message = Message
                    .datagram(text)
                    .messageId(messageId)
                    .from(COMPANY_NAME)
                    .to(client.getPhoneNumber())
                    .build();
            boolean sent = smsService.send(message);
            notification.setReceived(sent);
            notifications.add(notification);
        }

        for (ClientPhoneProjection client : paidDayClients) {
            var text = "Уважаемый " + client.getName() + " у Вас истекалься срок бесплатного хранения ваших грузов(" + client.getCargoQty() + "  место)";
            var messageId = String.format("%s-%d", client.getCode(), endPaidDay.toEpochSecond(ZoneOffset.UTC));
            var notification = Notification.notificationBuilder()
                    .sender(sender)
                    .receiverId(client.getId())
                    .phoneNumber(client.getPhoneNumber())
                    .type(NotificationType.STORAGE_EXPIRED)
                    .receiverCode(client.getCode())
                    .message(text)
                    .messageId(messageId)
                    .createdDate(LocalDateTime.now())
                    .build();

            var message = Message
                    .datagram(text)
                    .messageId(messageId)
                    .from(COMPANY_NAME)
                    .to(client.getPhoneNumber())
                    .build();
            boolean sent = smsService.send(message);
            notification.setReceived(sent);
            notifications.add(notification);
        }

        if (!notifications.isEmpty()) repository.saveAll(notifications);
    }

    @Override
    public void privatedMessage(NotificationRequest request) {
        var sender = SessionUtils.currentEmployee();
        var clients = clientRepository.findBy(ClientPhonePrivatedProjection.class);
        List<Notification> notifications = new ArrayList<>();
        for (ClientPhonePrivatedProjection client : clients) {
            var messageId = String.format("%s-%d", client.getCode(), Instant.now().getEpochSecond());

            var notification = Notification.notificationBuilder()
                    .sender(sender)
                    .receiverId(client.getId())
                    .phoneNumber(client.getPhoneNumber())
                    .type(NotificationType.CUSTOM_MESSAGE)
                    .receiverCode(client.getCode())
                    .message(request.getMessage())
                    .messageId(messageId)
                    .createdDate(LocalDateTime.of(LocalDate.now(), timeGenerate))
                    .build();

            var message = Message
                    .datagram(request.getMessage())
                    .messageId(messageId)
                    .from(COMPANY_NAME)
                    .to(client.getPhoneNumber())
                    .build();
            boolean sent = smsService.send(message);
            notification.setReceived(sent);

            notifications.add(notification);

        }
        repository.saveAll(notifications);
    }

}
