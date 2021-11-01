package tj.abad.duobtms.service.excel;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CargoTableRow {
    private Long id;
    private String product;
    private String customsCoda;
    private int quantity;
    private double weight;
    private double unitPrice;
    private double totalPrice;
}
