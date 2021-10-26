package tj.abad.duobtms.request.application;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.MoneyUnit;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class ApplicationClientBalanceRequest extends ApplicationRequest {
    @NotNull
    private Long clientId;
    @NotNull
    private ActionType actionType;

    @Builder(builderMethodName = "applicationClientBalanceRequestBuilder")
    public ApplicationClientBalanceRequest(Long id, MoneyUnit actualMoneyUnit, BigDecimal actualAmount, boolean convert,
                                           MoneyUnit convertMoneyUnit, BigDecimal currency, BigDecimal convertAmount,
                                           String description, Long clientId, ActionType actionType) {
        super(id, actualMoneyUnit, actualAmount, convert, convertMoneyUnit, currency, convertAmount, description);
        this.clientId = clientId;
        this.actionType = actionType;
    }
}
