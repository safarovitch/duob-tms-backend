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
    String code;
    double price;
    double baseRate;
    double vat;
    double totalRate;
    String description;
    @Enumerated(EnumType.STRING)
    Unit unit;
    Long productId;
    ProductDto productDto = null;

    @Builder(builderMethodName = "customCodeDtoBuilder")
    public CustomCodeDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String code,
                         double price, double baseRate, double vat, double totalRate, String description, Unit unit, Long productId, ProductDto productDto) {
        super(id, createdDate, updatedDate);
        this.code = code;
        this.price = price;
        this.baseRate = baseRate;
        this.vat = vat;
        this.totalRate = totalRate;
        this.description = description;
        this.unit = unit;
        this.productId = productId;
        this.productDto = productDto;
    }
}
