package tj.abad.duobtms.request;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.MoneyUnit;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class IncomeApplicationBalanceClientRequest {
    private Long id;
    private BigDecimal amount;
    private MoneyUnit moneyUnit;
    private BigDecimal currency;
    private BigDecimal totalUSD;
    private Long clientId;
    private ActionType actionType;
    private String description;

    @Builder(builderMethodName = "incomeApplicationBalanceClientRequestBuilder")
    public IncomeApplicationBalanceClientRequest(BigDecimal amount, MoneyUnit moneyUnit, BigDecimal currency, BigDecimal totalUSD,
                                                 Long clientId, ActionType actionType, String description) {
        this.amount = amount;
        this.moneyUnit = moneyUnit;
        this.currency = currency;
        this.totalUSD = totalUSD;
        this.clientId = clientId;
        this.actionType = actionType;
        this.description = description;
    }
}
