package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.ExchangeTransaction;
import tj.abad.duobtms.database.model.ExchangeTransaction_;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import static org.springframework.data.jpa.domain.Specification.where;

public class ExchangeTransactionSpecification {

    public static Specification<ExchangeTransaction> filter(GetAllRequestParams requestParams, Long employeeId) {
        return (root, query, cb) -> where(equalEmployee(employeeId))
                .and(betweenDate(requestParams))
                .and(search(requestParams.getSearch()))
                .toPredicate(root, query, cb);
    }

    public static Specification<ExchangeTransaction> search(String searchString) {
        return (root, query, cb) -> {
            if (!searchString.isEmpty()) {
                return cb.like(cb.lower(root.get(ExchangeTransaction_.DESCRIPTION)), cb.lower(cb.literal("%" + searchString + "%")));
            } else {
                return null;
            }
        };
    }

    private static Specification<ExchangeTransaction> equalEmployee(Long employeeId) {
        return (root, query, builder) -> {
            if (employeeId != null) {
                return builder.equal(root.get(ExchangeTransaction_.CREATED_BY), employeeId);
            } else {
                return null;
            }
        };
    }

    public static Specification<ExchangeTransaction> betweenDate(GetAllRequestParams requestParams) {
        return (root, query, builder) -> {
            if (requestParams.getStartDate() != null && requestParams.getEndDate() != null) {
                var startDate = LocalDate.parse(requestParams.getStartDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                var endDate = LocalDate.parse(requestParams.getEndDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
                return builder.between(root.get(ExchangeTransaction_.CREATED_DATE),
                        LocalDateTime.of(startDate, LocalTime.of(00, 00)), LocalDateTime.of(endDate, LocalTime.of(23, 59)));
            } else return null;
        };
    }
}
