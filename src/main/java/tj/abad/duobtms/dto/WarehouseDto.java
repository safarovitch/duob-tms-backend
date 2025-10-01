package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.MoneyUnit;

import javax.validation.constraints.NotBlank;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class WarehouseDto extends AbstractDto {
    @NotBlank(message = "Field must be filled")
    private String name;
    private boolean destination;
    private MoneyUnit secondaryMoneyUnit;

    @Builder(builderMethodName = "warehouseDtoBuilder")
    public WarehouseDto(Long id, LocalDateTime createdDate,
                        LocalDateTime updatedDate, String name, boolean destination, MoneyUnit secondaryMoneyUnit) {
        super(id, createdDate, updatedDate);
        this.name = name;
        this.destination = destination;
        this.secondaryMoneyUnit = secondaryMoneyUnit;
    }
}
