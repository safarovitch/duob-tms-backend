package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.Tariff_;
import tj.abad.duobtms.database.model.Truck;
import tj.abad.duobtms.database.model.Truck_;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class TruckSpecification {

    public static Specification<Truck> getSpecification(GetAllRequestParams requestParams) {

        Specification<Truck> specification = (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            query.distinct(true);
            var type = root.join(Truck_.TYPE, JoinType.INNER);
            predicates.add(builder.like(builder.upper(root.get(Truck_.NUMBER)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            predicates.add(builder.like(builder.upper(type.get("name")), "%" + requestParams.getSearch().toUpperCase() + "%"));
            return builder.or(predicates.toArray(new Predicate[0]));
        };

        return specification;
    }
}
