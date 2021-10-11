package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CargoDto {
    private String id;
    private String barcode;
    private Long syncDate;
    private String incomeCargoId;
    private Long warehouseId;
    private Long roadId;
    private String description;

    @Builder(builderMethodName = "cargoDtoBuilder")
    public CargoDto(String id, String barcode, Long syncDate, String incomeCargoId, Long warehouseId, Long roadId, String description) {
        this.id = id;
        this.barcode = barcode;
        this.syncDate = syncDate;
        this.incomeCargoId = incomeCargoId;
        this.warehouseId = warehouseId;
        this.roadId = roadId;
        this.description = description;
    }
}
