package tj.abad.duobtms.sync.projection;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.beans.factory.annotation.Value;
import tj.abad.duobtms.database.model.CargoStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

public interface CargoProjection {
    @Value("#{target.syncId}")
    String getId();

    String getBarcode();
    @Value("#{target.road != null ? target.road.id : 0.0}")
    Long getRoadId();
    @Value("#{target.warehouse != null ? target.warehouse.id : 0.0}")
    Long getWarehouseId();

    String getDescription();

    Long getSyncDate();
    @Value("#{target.incomeCargo.syncId}")
    String getIncomeCargoId();

    @Value(value = "#{@clientUtils.getDueDay(target.warehouse, target.arrivalDate)}")
    Long getDueDays();

    CargoStatus getStatus();

    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    LocalDateTime getArrivalDate();

    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    LocalDateTime getDateOfIssue();
}
