package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.Tariff;
import tj.abad.duobtms.database.model.Tariff_;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class TariffSpecification {

    public static Specification<Tariff> getSpecification(GetAllRequestParams requestParams) {

        Specification<Tariff> specification = (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();

            var warehouse = root.join(Tariff_.WAREHOUSE, JoinType.INNER);
            var cargoType = root.join(Tariff_.CARGO_TYPE, JoinType.INNER);
            query.distinct(true);
            predicates.add(builder.like(builder.upper(root.get("name")), "%" + requestParams.getSearch().toUpperCase() + "%"));
            predicates.add(builder.like(builder.upper(warehouse.get("name")), "%" + requestParams.getSearch().toUpperCase() + "%"));
            predicates.add(builder.like(builder.upper(cargoType.get("name")), "%" + requestParams.getSearch().toUpperCase() + "%"));

            return builder.or(predicates.toArray(new Predicate[0]));
        };

        return specification;
    }
}

