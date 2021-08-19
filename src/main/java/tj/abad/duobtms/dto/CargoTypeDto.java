package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class CargoTypeDto extends AbstractDto {
    private String name;
    private Boolean manualPrice;
    private Boolean negotiatedPrice;
    private Boolean calculationRateWeight;
    private Boolean discount;

    @Builder(builderMethodName = "cargoTypeBuilder")
    public CargoTypeDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate,
                        String name, Boolean manualPrice, Boolean negotiatedPrice, Boolean calculationRateWeight, Boolean discount) {
        super(id, createdDate, updatedDate);
        this.name = name;
        this.manualPrice = manualPrice;
        this.negotiatedPrice = negotiatedPrice;
        this.calculationRateWeight = calculationRateWeight;
        this.discount = discount;
    }
}
