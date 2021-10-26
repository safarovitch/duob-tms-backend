package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class CargoDetailsDto {
    private String barcode;
    private boolean groupCargo;
    private double lengthCargo;
    private double widthCargo;
    private double heightCargo;
    private double wightCargo;
    private double totalWeight;
    private double totalVolume;
    @Builder(builderMethodName = "cargoDetailsDtoBuilder")
    public CargoDetailsDto(String barcode, boolean groupCargo, double lengthCargo, double widthCargo, double heightCargo, double wightCargo, double totalWeight, double totalVolume) {
        this.barcode = barcode;
        this.groupCargo = groupCargo;
        this.lengthCargo = lengthCargo;
        this.widthCargo = widthCargo;
        this.heightCargo = heightCargo;
        this.wightCargo = wightCargo;
        this.totalWeight = totalWeight;
        this.totalVolume = totalVolume;
    }
}
