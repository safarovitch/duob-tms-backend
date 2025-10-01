package tj.abad.duobtms.database.projection;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.beans.factory.annotation.Value;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.application.ApplicationStatus;
import tj.abad.duobtms.database.model.application.ApplicationType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface ApplicationRoadAndDriverProjection {
    Long getId();

    @Value(value = "#{@roadUtils.roadWithId(target.road.id, target.road.road)}")
    String getRoadId();

    @Value(value = "#{!target.road.privateTruck ? target.road.truck.driver.name : 'Частная'}")
    String getDriverName();

    @Value(value = "#{!target.road.privateTruck ? target.road.truck.driver.id : null}")
    Long getDriverId();

    @Value(value = "#{target.createdBy.name}")
    String getCreatedByName();

    @Value(value = "#{target.createdBy.id}")
    String getCreatedById();

    ApplicationType getType();

    BigDecimal getBalanceTjs();

    BigDecimal getBalanceUsd();

    BigDecimal getActualAmount();

    MoneyUnit getActualMoneyUnit();

    BigDecimal getTotalAmount();

    MoneyUnit getConvertMoneyUnit();

    BigDecimal getConvertAmount();

    BigDecimal getCurrency();

    ApplicationStatus getStatus();

    String getDescription();

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDateTime getCreatedDate();

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDateTime getUpdatedDate();
}
