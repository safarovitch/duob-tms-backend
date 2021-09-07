package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.Driver;
import tj.abad.duobtms.database.model.Driver_;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class DriverSpacification {
    public static Specification<Driver> getSpecification(GetAllRequestParams requestParams) {

        Specification<Driver> specification = (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(builder.like(builder.upper(root.get(Driver_.NAME)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            predicates.add(builder.like(builder.upper(root.get(Driver_.PHONE_NUMBER)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            predicates.add(builder.like(builder.upper(root.get(Driver_.ADDRESS)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            query.distinct(true);
            return builder.or(predicates.toArray(new Predicate[0]));
        };

        return specification;
    }
}
