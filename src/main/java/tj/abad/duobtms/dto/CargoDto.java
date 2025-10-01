package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.CargoStatus;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class CargoDto {
    private String id;
    private boolean deleted;
    private String applicationId;
    private String barcode;
    private Long syncDate;
    private String incomeCargoId;
    private Long warehouseId;
    private Long roadId;
    private String description;
    private CargoStatus status;
    private LocalDateTime arrivalDate;
    private LocalDateTime dateOfIssue;
    private LocalDateTime dateOfReturn;
    private String createdDate;
    private double storagePrice;
    private double dueDays;
    private Long cargoStorageId;

    @Builder(builderMethodName = "cargoDtoBuilder")
    public CargoDto(String id, boolean deleted, String applicationId, String barcode, Long syncDate,
                    String incomeCargoId, Long warehouseId, Long roadId, String description, CargoStatus status,
                    LocalDateTime arrivalDate, LocalDateTime dateOfIssue, LocalDateTime dateOfReturn,
                    String createdDate, double storagePrice, double dueDays, Long cargoStorageId) {
        this.id = id;
        this.deleted = deleted;
        this.applicationId = applicationId;
        this.barcode = barcode;
        this.syncDate = syncDate;
        this.incomeCargoId = incomeCargoId;
        this.warehouseId = warehouseId;
        this.roadId = roadId;
        this.description = description;
        this.status = status;
        this.arrivalDate = arrivalDate;
        this.dateOfIssue = dateOfIssue;
        this.dateOfReturn = dateOfReturn;
        this.createdDate = createdDate;
        this.storagePrice = storagePrice;
        this.dueDays = dueDays;
        this.cargoStorageId = cargoStorageId;
    }
}
