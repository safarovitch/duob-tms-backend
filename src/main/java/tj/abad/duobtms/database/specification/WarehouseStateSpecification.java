package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.*;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;

import java.util.Locale;

import static org.springframework.data.jpa.domain.Specification.where;

public class WarehouseStateSpecification {


    public static Specification<IncomeCargo> equalWarehouse(Long warehouseId) {
        return (root, query, builder) -> {
            Join<IncomeCargo, Cargo> cargoJoin = root.join(IncomeCargo_.CARGOS, JoinType.LEFT);
            Join<Cargo, Warehouse> warehouseJoin = cargoJoin.join(Cargo_.WAREHOUSE, JoinType.LEFT);
            return builder.equal(warehouseJoin.get(Warehouse_.ID), warehouseId);
        };
    }

    public static Specification<IncomeCargo> equalStatus(CargoStatus status) {
        return (root, query, builder) -> {
            Join<IncomeCargo, Cargo> cargoCargoStatusJoin = root.join(IncomeCargo_.CARGOS, JoinType.LEFT);
            return builder.equal(cargoCargoStatusJoin.get(Cargo_.STATUS), status);
        };
    }

    public static Specification<IncomeCargo> findByRequestParams(GetAllRequestParams requestParams) {

        Specification<IncomeCargo> specification = where(equalStatus(CargoStatus.valueOf((String) requestParams.getExtraParams().get("status"))));

        if (requestParams.getExtraParams().get("warehouseId") != null) {
            specification = specification.and(equalWarehouse(Long.parseLong((String) requestParams.getExtraParams().get("warehouseId"))));
        }

        if (requestParams.getStartDate() != null && requestParams.getEndDate() != null) {
            specification = specification.and(CommonFilterSpecification.betweenDate(requestParams, IncomeCargo_.CREATED_DATE));
        }
        return specification;
    }
}
