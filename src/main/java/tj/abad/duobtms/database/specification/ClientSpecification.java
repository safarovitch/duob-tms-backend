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
            predicates.add(builder.like(root.get(Client_.NAME), "%" + requestParams.getSearch() + "%"));
            predicates.add(builder.like(root.get(Client_.CODE), "%" + requestParams.getSearch() + "%"));
            predicates.add(builder.like(root.get(Client_.PHONE_NUMBER), "%" + requestParams.getSearch() + "%"));

            return builder.or(predicates.toArray(new Predicate[0]));
        };
        return specification;
    }
}

