package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.Application;
import tj.abad.duobtms.database.model.ApplicationType;
import tj.abad.duobtms.database.model.Application_;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import static org.springframework.data.jpa.domain.Specification.where;

public class IncomeApplicationBalanceClientSpecification {

    public static Specification<Application> findByRequestParams(GetAllRequestParams requestParams) {
        Specification<Application> specification = where(defaultWhere());
        if (requestParams.getStartDate() != null && requestParams.getEndDate() != null) {
            specification = specification.and(betweenDate(requestParams));
        }
        return specification;
    }

    private static Specification<Application> defaultWhere() {
        return (root, query, builder) ->
                root.get(Application_.APPLICATION_TYPE).in(ApplicationType.INCOME_FILL_CLIENT_BALANCE, ApplicationType.OUTCOME_RETURN_CLIENT_BALANCE);
    }

    private static Specification<Application> betweenDate(GetAllRequestParams requestParams) {
        var startDate = LocalDate.parse(requestParams.getStartDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        var endDate = LocalDate.parse(requestParams.getEndDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        return (root, query, builder) -> builder.between(root.get(Application_.UPDATED_DATE),
                LocalDateTime.of(startDate, LocalTime.of(00, 00)), LocalDateTime.of(endDate, LocalTime.of(23, 59)));
    }
}

