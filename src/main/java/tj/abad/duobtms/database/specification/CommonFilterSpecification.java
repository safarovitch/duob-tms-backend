package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.database.model.Warehouse_;
import tj.abad.duobtms.database.model.application.*;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

import static org.springframework.data.jpa.domain.Specification.where;

public class CommonFilterSpecification<T>{

    public static final String APPLICATION_WAREHOUSE_ID="warehouseId";

    public static final String APPLICATION_ACTION_TYPE = "type";
    public static final String APPLICATION_STATUS="status";

    public static <T> Specification<T> betweenDate(GetAllRequestParams requestParams, String columnName) {
        var startDate = LocalDate.parse(requestParams.getStartDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        var endDate = LocalDate.parse(requestParams.getEndDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        return (root, query, builder) -> builder.between(root.get(columnName),
                LocalDateTime.of(startDate, LocalTime.of(00, 00)), LocalDateTime.of(endDate, LocalTime.of(23, 59)));
    }


    public static <T> Specification<T> equalWarehouse(Long warehouseId) {
        return (root, query, builder) -> {
            Join<Application, Warehouse> inWarehouseJoin = root.join(Application_.IN_WAREHOUSE, JoinType.LEFT);
            return builder.equal(inWarehouseJoin.get(Warehouse_.ID), warehouseId);
        };
    }

    public static <T> Specification<T> equalStatus(ApplicationStatus status) {
        return (root, query, builder) ->  builder.equal(root.get(Application_.STATUS), status);
    }
}
