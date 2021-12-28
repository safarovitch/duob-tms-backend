package tj.abad.duobtms.sync.projection;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.beans.factory.annotation.Value;

import java.time.LocalDateTime;

public interface CargoSyncProjection {
    @JsonProperty(value = "id")
    String getsync_id();

    boolean isDeleted();

    @JsonProperty(value = "applicationId")
    String getApplicationId();

    String getBarcode();

    @JsonProperty(value = "roadId")
    Long getroad_id();

    @JsonProperty(value = "warehouseId")
    Long getwarehouse_id();

    String getDescription();

    @JsonProperty(value = "syncDate")
    Long getsync_date();

    @JsonProperty(value = "incomeCargoId")
    String getIncomeCargoUUID();

    @Value(value = "#{target.id != null ? @cargoUtils.getDaysAfterExpiringFreeDays(target.id) : 0}")
    Long getDueDays();

    String getStatus();

    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    @JsonProperty(value = "arrivalDate")
    LocalDateTime getarrival_date();

    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    @JsonProperty(value = "dateOfIssue")
    LocalDateTime getdate_of_issue();

    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    @JsonProperty(value = "dateOfReturn")
    LocalDateTime getdate_of_return();

    @JsonProperty(value = "createdDate")
    String getcreated_date();

    @JsonProperty(value = "cargoStorageId")
    Long getcargo_storage_id();
}
