package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.database.model.Warehouse_;
import tj.abad.duobtms.database.model.application.ApplicationMoneyTransfer;
import tj.abad.duobtms.database.model.application.ApplicationMoneyTransfer_;
import tj.abad.duobtms.database.model.application.ApplicationStatus;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;

import static org.springframework.data.jpa.domain.Specification.where;

public class ApplicationMoneyTransferSpecification extends CommonFilterSpecification<ApplicationMoneyTransfer> {
    public static Specification<ApplicationMoneyTransfer> findByRequestParams(GetAllRequestParams requestParams) {
        Specification<ApplicationMoneyTransfer> specification = where(defaultWhere());

        if (requestParams.getExtraParams().get(APPLICATION_WAREHOUSE_ID) != null) {
            specification = specification.and(equalMTWarehouse((Long) requestParams.getExtraParams().get(APPLICATION_WAREHOUSE_ID)));
        }

        if (requestParams.getExtraParams().get(APPLICATION_STATUS) != "") {
            specification = specification.and(CommonFilterSpecification.equalStatus((ApplicationStatus.valueOf(String.valueOf(requestParams.getExtraParams().get(APPLICATION_STATUS))))));
        }

        if (requestParams.getStartDate() != null && requestParams.getEndDate() != null) {
            specification = specification.and(CommonFilterSpecification.betweenDate(requestParams, ApplicationMoneyTransfer_.UPDATED_DATE));
        }

        return specification;
    }

    private static Specification<ApplicationMoneyTransfer> defaultWhere() {
        return (root, query, builder) ->
                builder.isNotNull(root.get(ApplicationMoneyTransfer_.TO_WAREHOUSE));
    }

    private static Specification<ApplicationMoneyTransfer> equalMTWarehouse(Long warehouseId) {
        return (root, query, builder) -> {
            query.distinct(true);
            Join<ApplicationMoneyTransfer, Warehouse> inWarehouseJoin = root.join(ApplicationMoneyTransfer_.IN_WAREHOUSE, JoinType.LEFT);
            Join<ApplicationMoneyTransfer, Warehouse> toWarehouseJoin = root.join(ApplicationMoneyTransfer_.TO_WAREHOUSE, JoinType.LEFT);
            var equalInWarehouse = builder.equal(inWarehouseJoin.get(Warehouse_.ID), warehouseId);
            var equalToWarehouse = builder.and(root.get(ApplicationMoneyTransfer_.STATUS).in(ApplicationStatus.ON_ROAD, ApplicationStatus.PAID), builder.equal(toWarehouseJoin.get(Warehouse_.ID), warehouseId));

            return builder.or(equalToWarehouse, equalInWarehouse);
        };
    }
}
