package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.Client;
import tj.abad.duobtms.database.model.Client_;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class ClientSpecification {

    public static Specification<Client> getSpecification(GetAllRequestParams requestParams) {

        Specification<Client> specification = (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            query.distinct(true);
            predicates.add(builder.like(builder.upper(root.get(Client_.NAME)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            predicates.add(builder.like(builder.upper(root.get(Client_.CODE)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            predicates.add(builder.like(builder.upper(root.get(Client_.PHONE_NUMBER)), "%" + requestParams.getSearch().toUpperCase() + "%"));

            return builder.or(predicates.toArray(new Predicate[0]));
        };
        return specification;
    }
}

