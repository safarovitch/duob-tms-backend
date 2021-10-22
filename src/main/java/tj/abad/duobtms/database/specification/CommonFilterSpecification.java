package tj.abad.duobtms.database.specification;

import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.*;
import tj.abad.duobtms.request.GetAllRequestParams;

import javax.persistence.criteria.Join;
import javax.persistence.criteria.JoinType;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class CommonFilterSpecification {

    public static final String APPLICATION_WAREHOUSE_ID="warehouseId";
    public static final String APPLICATION_STATUS="applicationStatus";


    public static Specification<Application> betweenDate(GetAllRequestParams requestParams, String metamodel) {
        var startDate = LocalDate.parse(requestParams.getStartDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        var endDate = LocalDate.parse(requestParams.getEndDate(), DateTimeFormatter.ofPattern("yyyy-MM-dd"));
        return (root, query, builder) -> builder.between(root.get(metamodel),
                LocalDateTime.of(startDate, LocalTime.of(00, 00)), LocalDateTime.of(endDate, LocalTime.of(23, 59)));
    }

    public static Specification<Application> equalWarehouse(Long warehouseId) {
        return (root, query, builder) -> {
            Join<Application, Warehouse> inWarehouseJoin = root.join(Application_.IN_WAREHOUSE, JoinType.LEFT);
            return builder.equal(inWarehouseJoin.get(Warehouse_.ID), warehouseId);
        };
    }

    public static Specification<Application> equalStatus(ApplicationStatus applicationStatus) {
        return (root, query, builder) -> {
            return builder.equal(root.get(Application_.STATUS), applicationStatus);
        };
    }
}
