package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.Unit;

import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class CustomCodeDto extends AbstractDto {
    private String code;
    private double price;
    private double baseRate;
    private double vat;
    private double totalPrice;
    private String description;
    @Enumerated(EnumType.STRING)
    private Unit unit;
    private Long productId;
    private ProductDto productDto = null;
    private boolean defaultValue;
    private double kgPerPlace;

    @Builder(builderMethodName = "customCodeDtoBuilder")
    public CustomCodeDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String code, double price,
                         double baseRate, double vat, double totalPrice, String description, Unit unit, Long productId,
                         ProductDto productDto, boolean defaultValue, double kgPerPlace) {
        super(id, createdDate, updatedDate);
        this.code = code;
        this.price = price;
        this.baseRate = baseRate;
        this.vat = vat;
        this.totalPrice = totalPrice;
        this.description = description;
        this.unit = unit;
        this.productId = productId;
        this.productDto = productDto;
        this.defaultValue = defaultValue;
        this.kgPerPlace = kgPerPlace;
    }
}
