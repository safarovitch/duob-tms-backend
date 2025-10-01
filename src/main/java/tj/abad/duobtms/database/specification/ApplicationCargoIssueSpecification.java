package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.application.ApplicationArticle;
import tj.abad.duobtms.database.model.application.ApplicationCargoIssue;
import tj.abad.duobtms.database.model.application.ApplicationCargoIssue_;
import tj.abad.duobtms.database.model.application.ApplicationStatus;
import tj.abad.duobtms.request.GetAllRequestParams;

import static org.springframework.data.jpa.domain.Specification.where;

public class ApplicationCargoIssueSpecification extends CommonFilterSpecification<ApplicationCargoIssue> {
    public static Specification<ApplicationCargoIssue> findByRequestParams(GetAllRequestParams requestParams) {
        Specification<ApplicationCargoIssue> specification = where(defaultWhere());

        if (requestParams.getExtraParams().get(APPLICATION_WAREHOUSE_ID) != null) {
            specification = specification.and(CommonFilterSpecification.equalWarehouse((Long) requestParams.getExtraParams().get(APPLICATION_WAREHOUSE_ID)));
        }

        if (requestParams.getStartDate() != null && requestParams.getEndDate() != null) {
            specification = specification.and(betweenDate(requestParams, ApplicationCargoIssue_.UPDATED_DATE));
        }
        return specification;
    }

    private static Specification<ApplicationCargoIssue> defaultWhere() {
        return (root, query, builder) -> builder.isNotNull(root.get(ApplicationCargoIssue_.CLIENT));
    }
}
