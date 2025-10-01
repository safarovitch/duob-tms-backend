package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.*;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

import static org.springframework.data.jpa.domain.Specification.where;

public class WarehouseStateSpecification {

    public static Specification<IncomeCargo> conditionWithCargo(GetAllRequestParams requestParams) {
        return (root, query, builder) -> {
            Join<IncomeCargo, Cargo> cargoJoin = root.join(IncomeCargo_.CARGOS, JoinType.INNER);

            List<Predicate> predicates = new ArrayList<>();
            var status = CargoStatus.valueOf(String.valueOf(requestParams.getExtraParams().get("status")));

            predicates.add(builder.equal(cargoJoin.get(Cargo_.STATUS), status));

            if (requestParams.getExtraParams().get("warehouseId") != null) {
                Join<Cargo, Warehouse> warehouseJoin = cargoJoin.join(Cargo_.WAREHOUSE, JoinType.INNER);
                var warehouseId = Long.parseLong(String.valueOf(requestParams.getExtraParams().get("warehouseId")));
                predicates.add(builder.equal(warehouseJoin.get(Warehouse_.ID), warehouseId));
            }

            if (!String.valueOf(requestParams.getExtraParams().get("barcode")).equals("")) {
                var barcode = String.valueOf(requestParams.getExtraParams().get("barcode"));
                predicates.add(builder.like(cargoJoin.get(Cargo_.BARCODE), "%" + barcode + "%"));
            }
            return builder.and(predicates.toArray(new Predicate[0]));
        };
    }

    public static Specification<IncomeCargo> likeClientCode(String code) {
        return (root, query, builder) -> {
            Join<IncomeCargo, Client> cargoCargoStatusJoin = root.join(IncomeCargo_.CLIENT, JoinType.INNER);
            return builder.like(cargoCargoStatusJoin.get(Client_.CODE), "%" + code + "%");
        };
    }

    public static Specification<IncomeCargo> findByRequestParams(GetAllRequestParams requestParams) {
        Specification<IncomeCargo> specification = where(conditionWithCargo(requestParams));

        if (!String.valueOf(requestParams.getExtraParams().get("clientCode")).equals("")) {
            specification = specification.and(likeClientCode(String.valueOf(requestParams.getExtraParams().get("clientCode"))));
        }

        if (requestParams.getStartDate() != null && requestParams.getEndDate() != null) {
            specification = specification.and(CommonFilterSpecification.betweenDate(requestParams, IncomeCargo_.CREATED_DATE));
        }
        return specification;
    }
}
