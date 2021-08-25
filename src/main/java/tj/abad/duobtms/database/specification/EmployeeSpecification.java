package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.database.model.Employee_;
import tj.abad.duobtms.database.model.Role;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeSpecification {

    public static Specification<Employee> getSpecification(GetAllRequestParams requestParams, List<Role> roles) {

        Specification<Employee> specification = (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(builder.like(builder.upper(root.get(Employee_.NAME)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            predicates.add(builder.like(builder.upper(root.get(Employee_.CODE)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            predicates.add(builder.like(builder.upper(root.get(Employee_.PHONE_NUMBER)), "%" + requestParams.getSearch().toUpperCase() + "%"));
            query.distinct(true);
            if (roles != null && !roles.isEmpty()) {
                Join<Employee, Role> joinUserRole = root.joinSet(Employee_.ROLES, JoinType.INNER);
                predicates.add(joinUserRole.in(roles));
            }

            return builder.and(predicates.toArray(new Predicate[0]));
        };


        return specification;
    }
}

