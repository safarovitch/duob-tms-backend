package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.Notification;
import tj.abad.duobtms.database.model.NotificationType;
import tj.abad.duobtms.database.model.Notification_;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import static org.springframework.data.jpa.domain.Specification.where;

public class NotificationSpecification {
    private static final String NOTIFICATION_TYPE = "TYPE";

    public static Specification<Notification> findByRequestParams(GetAllRequestParams requestParams, Long clientId) {
        Specification<Notification> specification = where(defaultWhere(clientId));

        if (requestParams.getExtraParams().get(NOTIFICATION_TYPE) != null) {
            specification = specification.and(equalType(requestParams));
        }

        if (requestParams.getStartDate() != null && requestParams.getEndDate() != null) {
            specification = specification.and(betweenDate(requestParams));
        }
        return specification;
    }

    private static Specification<Notification> defaultWhere(Long clientId) {
        return (root, query, builder) ->
                builder.equal(root.get(Notification_.RECEIVER_ID), clientId);
    }

    private static Specification<Notification> equalType(GetAllRequestParams requestParams) {
        return (root, query, builder) ->
                builder.equal(root.get(Notification_.TYPE), NotificationType.valueOf(String.valueOf(requestParams.getExtraParams().get(NOTIFICATION_TYPE))));
    }

    public static Specification<Notification> betweenDate(GetAllRequestParams requestParams) {
        var startDate = LocalDate.parse(requestParams.getStartDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        var endDate = LocalDate.parse(requestParams.getEndDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        return (root, query, builder) -> builder.between(root.get(Notification_.CREATED_DATE),
                LocalDateTime.of(startDate, LocalTime.of(00, 00)), LocalDateTime.of(endDate, LocalTime.of(23, 59)));
    }
}
