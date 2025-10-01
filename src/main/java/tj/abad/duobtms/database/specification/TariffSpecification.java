package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.Tariff;
import tj.abad.duobtms.database.model.Tariff_;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class TariffSpecification {

    public static Specification<Tariff> getSpecification(GetAllRequestParams requestParams) {

        Specification<Tariff> specification = (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();

            Join<Tariff, Warehouse> warehouse = root.join(Tariff_.WAREHOUSE, JoinType.INNER);
            var parentP = builder.isNull(root.get(Tariff_.parent));
            var nameP = builder.like(builder.upper(root.get("name")), "%" + requestParams.getSearch().toUpperCase() + "%");
            var warehouseP = builder.like(builder.upper(warehouse.get("name")), "%" + requestParams.getSearch().toUpperCase() + "%");

            return builder.and(parentP, builder.or(nameP, builder.or(warehouseP)));
        };

        return specification;
    }
}

