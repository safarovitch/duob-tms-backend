package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.application.ApplicationClientBalance;
import tj.abad.duobtms.database.model.application.ApplicationClientBalance_;
import tj.abad.duobtms.database.model.application.ApplicationStatus;
import tj.abad.duobtms.database.model.application.ApplicationType;
import tj.abad.duobtms.request.GetAllRequestParams;

import static org.springframework.data.jpa.domain.Specification.where;

public class ApplicationClientBalanceSpecification extends CommonFilterSpecification<ApplicationClientBalance> {

    public static Specification<ApplicationClientBalance> findByRequestParams(GetAllRequestParams requestParams) {
        Specification<ApplicationClientBalance> specification = where(defaultWhere(requestParams));

        if (requestParams.getExtraParams().get(APPLICATION_WAREHOUSE_ID) != null) {
            specification = specification.and(equalWarehouse((Long) requestParams.getExtraParams().get(APPLICATION_WAREHOUSE_ID)));
        }

        if (requestParams.getExtraParams().get(APPLICATION_STATUS) != "") {
            specification = specification.and(equalStatus((ApplicationStatus.valueOf(String.valueOf(requestParams.getExtraParams().get(APPLICATION_STATUS))))));
        }

        if (requestParams.getStartDate() != null && requestParams.getEndDate() != null) {
            specification = specification.and(betweenDate(requestParams, ApplicationClientBalance_.UPDATED_DATE));
        }
        return specification;
    }

    private static Specification<ApplicationClientBalance> defaultWhere(GetAllRequestParams requestParams) {
        return (root, query, builder) ->
                builder.equal(root.get(ApplicationClientBalance_.TYPE), ApplicationType.valueOf(String.valueOf(requestParams.getExtraParams().get(APPLICATION_ACTION_TYPE))));
    }
}

