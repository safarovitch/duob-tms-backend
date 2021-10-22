//package tj.abad.duobtms.database.specification;
//
//import org.springframework.data.jpa.domain.Specification;
//import tj.abad.duobtms.database.model.*;
//import tj.abad.duobtms.request.GetAllRequestParams;
//
//import javax.persistence.criteria.Join;
//import javax.persistence.criteria.JoinType;
//
//import static org.springframework.data.jpa.domain.Specification.where;
//import static tj.abad.duobtms.database.specification.CommonFilterSpecification.APPLICATION_STATUS;
//import static tj.abad.duobtms.database.specification.CommonFilterSpecification.APPLICATION_WAREHOUSE_ID;
//
//public class OutcomeApplicationTransferWarehouseSpecification {
//    public static Specification<Application> findByRequestParams(GetAllRequestParams requestParams) {
//        Specification<Application> specification = where(defaultWhere());
//
//        if (requestParams.getExtraParams().get(APPLICATION_WAREHOUSE_ID) != null) {
//            specification = specification.and(equalWarehouse((Long) requestParams.getExtraParams().get(APPLICATION_WAREHOUSE_ID)));
//        }
//
//        if (requestParams.getExtraParams().get(APPLICATION_STATUS) != "") {
//            specification = specification.and(CommonFilterSpecification.equalStatus((ApplicationStatus.valueOf(String.valueOf(requestParams.getExtraParams().get(APPLICATION_STATUS))))));
//        }
//
//        if (requestParams.getStartDate() != null && requestParams.getEndDate() != null) {
//            specification = specification.and(CommonFilterSpecification.betweenDate(requestParams, Application_.UPDATED_DATE));
//        }
//
//        return specification;
//    }
//
//    private static Specification<Application> defaultWhere() {
//        return (root, query, builder) ->
//                builder.equal(root.get(Application_.APPLICATION_TYPE), ApplicationType.OUTCOME_TRANSFER_WAREHOUSE);
//    }
//
//    private static Specification<Application> equalWarehouse(Long warehouseId) {
//        return (root, query, builder) -> {
//            query.distinct(true);
//            Join<Application, Warehouse> inWarehouseJoin = root.join(Application_.IN_WAREHOUSE, JoinType.LEFT);
//            Join<Application, Warehouse> toWarehouseJoin = root.join(Application_.TO_WAREHOUSE, JoinType.LEFT);
//            var equalInWarehouse = builder.equal(inWarehouseJoin.get(Warehouse_.ID), warehouseId);
//            var equalToWarehouse = builder.and(root.get(Application_.STATUS).in(ApplicationStatus.ON_ROAD, ApplicationStatus.PAID), builder.equal(toWarehouseJoin.get(Warehouse_.ID), warehouseId));
//
//            return builder.or(equalToWarehouse, equalInWarehouse);
//        };
//    }
//}
