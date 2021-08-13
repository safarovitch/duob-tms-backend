package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.*;

import javax.persistence.criteria.*;
import java.util.Map;

public class EmployeeSpecification {

    public static Specification<Employee> isDeleted() {
        return new Specification<Employee>() {
            public Predicate toPredicate(Root<Employee> root, CriteriaQuery<?> query, CriteriaBuilder cb) {
                return cb.isFalse(root.get(Employee_.DELETED));
            }
        };
    }

    public static Specification<Employee> likeName(String name) {
        return new Specification<Employee>() {
            public Predicate toPredicate(Root<Employee> root, CriteriaQuery<?> query, CriteriaBuilder cb) {
                return cb.like(root.get(Employee_.NAME), "%$name%");
            }
        };
    }

    public static Specification<Employee> role(Long roleId) {
        return new Specification<Employee>() {
            public Predicate toPredicate(Root<Employee> root, CriteriaQuery<?> query, CriteriaBuilder cb) {
                query.distinct(true);
                Join<Employee, Role> joinUserRole = root.joinSet(Employee_.ROLES, JoinType.INNER);
                return joinUserRole.in(roleId);
            }
        };
    }

    public  static Specification<Employee> getSpecification(Map<String, String> params) {
        Specification<Employee> specification = Specification.where(isDeleted());
        if (params.isEmpty()) {
            return specification;
        }
        for (Map.Entry<String, String> mp : params.entrySet()) {
            if (mp.getKey() == "name") {
                specification.and(likeName(mp.getValue()));
            }
        }
        return specification;
    }
}

