package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.CustomCode;
import tj.abad.duobtms.database.model.CustomCode_;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class CustomCodeSpecification {

    public static Specification<CustomCode> getSpecification(GetAllRequestParams requestParams) {

        Specification<CustomCode> specification = (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(builder.like(root.get(CustomCode_.CODE), "%" + requestParams.getSearch() + "%"));

            var product = root.join(CustomCode_.PRODUCT, JoinType.INNER);
            predicates.add(builder.like(product.get("name"), "%" + requestParams.getSearch() + "%"));

            return builder.or(predicates.toArray(new Predicate[0]));
        };

        return specification;
    }
}

