package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.Truck;
import tj.abad.duobtms.database.model.Truck_;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class TruckSpecification {

    public static Specification<Truck> getSpecification(GetAllRequestParams requestParams) {

        Specification<Truck> specification = (root, query, builder) ->{
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(builder.like(builder.upper(root.get(Truck_.TRUCK_TYPE)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            predicates.add(builder.like(builder.upper(root.get(Truck_.TANK_CAPACITY)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            predicates.add(builder.like(builder.upper(root.get(Truck_.LIFTING_CAPACITY)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            predicates.add(builder.like(builder.upper(root.get(Truck_.TRUCK_NUMBER)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            predicates.add(builder.like(builder.upper(root.get(Truck_.TOTAL_BODY_CAPACITY)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            predicates.add(builder.like(builder.upper(root.get(Truck_.RESIDUE_OF_TANK)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            query.distinct(true);
            return builder.or(predicates.toArray(new Predicate[0]));
        };

        return specification;
    }
}
