package tj.abad.duobtms.service.excel;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CargoTableRow {
    private Long id;
    private String product;
    private String customsCoda;
    private Double quantity;
    private Double weight;
    private Double unitPrice;
    private Double totalPrice;
}
