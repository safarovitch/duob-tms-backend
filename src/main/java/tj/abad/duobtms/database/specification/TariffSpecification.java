package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.Employee_;
import tj.abad.duobtms.database.model.Tariff;
import tj.abad.duobtms.database.model.Tariff_;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class TariffSpecification {

    public static Specification<Tariff> getSpecification(GetAllRequestParams requestParams) {

        Specification<Tariff> specification = (root, query, builder) -> {
            List<Predicate> predicates = new ArrayList<>();
            predicates.add(builder.like(root.get(Tariff_.NAME), "%" + requestParams.getSearch() + "%"));


            return builder.and(predicates.toArray(new Predicate[0]));
        };


        return specification;
    }
}

