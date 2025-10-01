package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.FuelTransaction;
import tj.abad.duobtms.database.model.FuelTransaction_;
import tj.abad.duobtms.database.model.Truck;
import tj.abad.duobtms.database.model.Truck_;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import static org.springframework.data.jpa.domain.Specification.where;

public class FuelTransactionSpecification {

    public static Specification<FuelTransaction> findByRequestParams(GetAllRequestParams requestParams) {
        Specification<FuelTransaction> specification = where(defaultWhere());
        if (requestParams.getStartDate() != null && requestParams.getEndDate() != null) {
            specification = specification.and(betweenDate(requestParams));
        }
        if (!requestParams.getSearch().isBlank()) {
            specification = specification.and(search(requestParams.getSearch()));
        }
        return specification;
    }

    private static Specification<FuelTransaction> defaultWhere() {
        return (root, query, builder) -> builder.gt(root.get(FuelTransaction_.ID), 0);
    }

    private static Specification<FuelTransaction> betweenDate(GetAllRequestParams requestParams) {
        var startDate = LocalDate.parse(requestParams.getStartDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        var endDate = LocalDate.parse(requestParams.getEndDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        return (root, query, builder) -> builder.between(root.get(FuelTransaction_.UPDATED_DATE),
                LocalDateTime.of(startDate, LocalTime.of(00, 00)), LocalDateTime.of(endDate, LocalTime.of(23, 59)));
    }

    private static Specification<FuelTransaction> search(String input) {
        return (root, query, builder) -> {
            Join<FuelTransaction, Truck> joinFromTruck = root.join(FuelTransaction_.FROM_TRUCK, JoinType.LEFT);
            Join<FuelTransaction, Truck> joinToTruck = root.join(FuelTransaction_.TO_TRUCK, JoinType.LEFT);
            return builder.or(builder.like(builder.upper(joinFromTruck.get(Truck_.NUMBER)), "%" + input.toUpperCase() + "%"),
                    builder.like(builder.upper(joinToTruck.get(Truck_.NUMBER)), "%" + input.toUpperCase() + "%"));
        };
    }
}

