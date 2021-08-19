package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.CustomCode;
import tj.abad.duobtms.database.model.CustomCode_;
import tj.abad.duobtms.database.model.Product;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class CustomCodeSpecification {

    public static Specification<CustomCode> getSpecification(GetAllRequestParams requestParams) {

        Specification<CustomCode> specification = (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(builder.like(root.get(CustomCode_.CODE), "%" + requestParams.getSearch() + "%"));
//            predicates.add(builder.like(root.get(CustomCode_.BASE_RATE), "%" + requestParams.getSearch() + "%"));
//            predicates.add(builder.like(root.get(CustomCode_.DESCRIPTION), "%" + requestParams.getSearch() + "%"));
//            predicates.add(builder.like(root.get(CustomCode_.VAT), "%" + requestParams.getSearch() + "%"));

//            Join<CustomCode, Product> joinUserRole = root.joinSet(CustomCode_.PRODUCT, JoinType.INNER);


            return builder.or(predicates.toArray(new Predicate[0]));
        };


        return specification;
    }
}

