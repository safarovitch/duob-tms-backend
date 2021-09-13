package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.Trailer;
import tj.abad.duobtms.database.model.Trailer_;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class TrailerSpecification {

    public static Specification<Trailer> getSpecification(GetAllRequestParams requestParams) {

        Specification<Trailer> specification = (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(builder.like(builder.upper(root.get(Trailer_.TRAILER_NUMBER)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            query.distinct(true);
            return builder.or(predicates.toArray(new Predicate[0]));
        };

        return specification;
    }
}
