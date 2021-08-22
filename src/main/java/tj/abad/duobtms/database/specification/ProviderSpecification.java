package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.Provider;
import tj.abad.duobtms.database.model.Provider_;
import tj.abad.duobtms.database.model.Role;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class ProviderSpecification {
    public static Specification<Provider> getSpecification(GetAllRequestParams requestParams) {

        Specification<Provider> specification = (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(builder.like(root.get(Provider_.NAME), "%" + requestParams.getSearch() + "%"));

//            if (roles != null && !roles.isEmpty()) {
//                Join<Provider, Role> joinUserRole = root.joinSet(Provider_.ROLES, JoinType.INNER);
//                predicates.add(joinUserRole.in(roles));
//            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };


        return specification;
    }
}
