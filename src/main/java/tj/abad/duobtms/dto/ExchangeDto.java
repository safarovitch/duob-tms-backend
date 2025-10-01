package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.MoneyUnit;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class ExchangeDto extends AbstractDto {
    MoneyUnit unit;
    Double currency;

    @Builder(builderMethodName = "exchangeDtoBuilder")
    public ExchangeDto(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, MoneyUnit unit, Double currency) {
        super(id, createdDate, updatedDate);
        this.unit = unit;
        this.currency = currency;
    }
}
