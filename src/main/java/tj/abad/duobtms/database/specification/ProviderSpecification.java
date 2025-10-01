package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.Provider;
import tj.abad.duobtms.database.model.Provider_;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class ProviderSpecification {
    public static Specification<Provider> getSpecification(GetAllRequestParams requestParams) {

        Specification<Provider> specification = (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(builder.like(builder.upper(root.get(Provider_.NAME)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            predicates.add(builder.like(builder.upper(root.get(Provider_.PHONE_NUMBER)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            predicates.add(builder.like(builder.upper(root.get(Provider_.ADDRESS)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            predicates.add(builder.like(builder.upper(root.get(Provider_.CODE)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            query.distinct(true);
            return builder.or(predicates.toArray(new Predicate[0]));
        };


        return specification;
    }
}
