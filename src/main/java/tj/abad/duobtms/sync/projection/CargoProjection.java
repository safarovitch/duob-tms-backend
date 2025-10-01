package tj.abad.duobtms.sync.projection;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.beans.factory.annotation.Value;
import tj.abad.duobtms.database.model.CargoStatus;

import java.time.LocalDateTime;

public interface CargoProjection {
    @Value("#{target.syncId}")
    String getId();

    @Value("#{target.application !=null ? target.application.syncId : null}")
    String getApplicationId();

    String getBarcode();

    @Value("#{target.road != null ? target.road.id : null}")
    Long getRoadId();

    @Value("#{target.warehouse != null ? target.warehouse.id : null}")
    Long getWarehouseId();

    String getDescription();

    Long getSyncDate();

    @Value("#{target.incomeCargo.syncId}")
    String getIncomeCargoId();

    @Value(value = "#{@cargoUtils.getDaysAfterExpiringFreeDays(target)}")
    Long getDueDays();

    CargoStatus getStatus();

    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    LocalDateTime getArrivalDate();

    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    LocalDateTime getDateOfIssue();

    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    LocalDateTime getDateOfReturn();

    String getCreatedDate();

    @Value(value = "#{@roadUtils.round(@cargoUtils.getStoragePrice(target), 3)}")
    double getStoragePrice();
}
