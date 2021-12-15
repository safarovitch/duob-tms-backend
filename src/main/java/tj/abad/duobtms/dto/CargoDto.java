package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.CargoStatus;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class CargoDto {
    private String id;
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
    private String createdDate;

    @Builder(builderMethodName = "cargoDtoBuilder")
    public CargoDto(String id, String applicationId, String barcode, Long syncDate, String incomeCargoId, Long warehouseId, Long roadId,
                    String description, CargoStatus status, LocalDateTime arrivalDate, LocalDateTime dateOfIssue, String createdDate) {
        this.id = id;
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
        this.createdDate = createdDate;
    }
}
