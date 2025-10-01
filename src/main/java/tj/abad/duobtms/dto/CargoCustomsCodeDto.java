package tj.abad.duobtms.dto;

import lombok.Builder;
import lombok.Data;
import tj.abad.duobtms.database.model.Unit;

@Data
@Builder
public class CargoCustomsCodeDto {
    private String product;
    private String customsCode;
    private double customsCost;
    private Unit customsUnit;
    private int quantity;
    private double weight;
}
