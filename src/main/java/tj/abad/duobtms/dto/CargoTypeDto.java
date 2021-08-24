package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class CargoTypeDto extends AbstractDto {
    private String name;
    private boolean manualPrice;
    private boolean negotiatedPrice;
    private boolean calculationRateWeight;
    private boolean discount;

    @Builder(builderMethodName = "cargoTypeBuilder")
    public CargoTypeDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String name,
                        boolean manualPrice, boolean negotiatedPrice, boolean calculationRateWeight, boolean discount) {
        super(id, createdDate, updatedDate);
        this.name = name;
        this.manualPrice = manualPrice;
        this.negotiatedPrice = negotiatedPrice;
        this.calculationRateWeight = calculationRateWeight;
        this.discount = discount;
    }
}
