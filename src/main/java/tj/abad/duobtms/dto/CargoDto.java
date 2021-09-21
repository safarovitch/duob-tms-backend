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

    @Builder(builderMethodName = "cargoDtoBuilder")
    public CargoDto(String id, String barcode, Long syncDate, String incomeCargoId) {
        this.id = id;
        this.barcode = barcode;
        this.syncDate = syncDate;
        this.incomeCargoId = incomeCargoId;
    }
}
