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
import static tj.abad.duobtms.database.specification.CommonFilterSpecification.APPLICATION_WAREHOUSE_ID;

public class IncomeApplicationArticleSpecification {

    public static Specification<Application> findByRequestParams(GetAllRequestParams requestParams) {
        Specification<Application> specification = where(defaultWhere());

        if (requestParams.getExtraParams().get(APPLICATION_WAREHOUSE_ID) != null) {
            specification = specification.and(CommonFilterSpecification.equalWarehouse((Long) requestParams.getExtraParams().get(APPLICATION_WAREHOUSE_ID)));
        }
        if (requestParams.getStartDate() != null && requestParams.getEndDate() != null) {
            specification = specification.and(CommonFilterSpecification.betweenDate(requestParams,Application_.UPDATED_DATE));
        }
        return specification;
    }

    private static Specification<Application> defaultWhere() {
        return (root, query, builder) ->
                builder.equal(root.get(Application_.APPLICATION_TYPE), ApplicationType.INCOME_BY_ARTICLE);
    }
}

