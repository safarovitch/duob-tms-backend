package tj.abad.duobtms.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.RefuelingType;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class FuelDto extends AbstractDto {
    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    LocalDateTime refuelingDate;
    Double liter;
    Double price;
    Double totalPrice;
    MoneyUnit unit;
    String description;
    RefuelingType type;
    Long roadId;

    @Builder(builderMethodName = "fuelDtoBuilder")
    public FuelDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, LocalDateTime refuelingDate,
                   Double liter, Double price, Double totalPrice, MoneyUnit unit, String description, RefuelingType type, Long roadId) {
        super(id, createdDate, updatedDate);
        this.refuelingDate = refuelingDate;
        this.liter = liter;
        this.price = price;
        this.totalPrice = totalPrice;
        this.unit = unit;
        this.description = description;
        this.type = type;
        this.roadId = roadId;
    }
}
