package tj.abad.duobtms.request;

import lombok.Builder;
import lombok.Data;
import tj.abad.duobtms.database.model.MoneyUnit;

import java.math.BigDecimal;

@Data
public class OutcomeApplicationTransferWarehouseRequest {
    private Long id;
    private BigDecimal amount;
    private Long toWarehouseId;
    private MoneyUnit moneyUnit;
    private String description;

    @Builder(builderMethodName = "outcomeApplicationTransferWarehouseRequestBuilder")
    public OutcomeApplicationTransferWarehouseRequest(Long id, BigDecimal amount, Long toWarehouseId, MoneyUnit moneyUnit, String description) {
        this.id = id;
        this.amount = amount;
        this.toWarehouseId = toWarehouseId;
        this.moneyUnit = moneyUnit;
        this.description = description;
    }
}
