package tj.abad.duobtms.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class CargoDetailsDto {
    private String barcode;
    private boolean groupCargo;
    private String product;
    private String type;
    private double lengthCargo;
    private double widthCargo;
    private double heightCargo;
    private double wightCargo;
    private double totalWeight;
    private double totalVolume;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime createdDate;

    @Builder(builderMethodName = "cargoDetailsDtoBuilder")
    public CargoDetailsDto(String barcode, boolean groupCargo, String product, String type, double lengthCargo,
                           double widthCargo, double heightCargo, double wightCargo, double totalWeight,
                           double totalVolume, LocalDateTime createdDate) {
        this.barcode = barcode;
        this.groupCargo = groupCargo;
        this.product = product;
        this.type = type;
        this.lengthCargo = lengthCargo;
        this.widthCargo = widthCargo;
        this.heightCargo = heightCargo;
        this.wightCargo = wightCargo;
        this.totalWeight = totalWeight;
        this.totalVolume = totalVolume;
        this.createdDate = createdDate;
    }
}
