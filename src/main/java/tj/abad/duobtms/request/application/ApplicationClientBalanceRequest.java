package tj.abad.duobtms.request.application;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import tj.abad.duobtms.database.model.MoneyUnit;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Objects;

@Getter
@Setter
public class ApplicationClientBalanceRequest extends ApplicationRequest {
    @NotNull
    private Long clientId;
    @NotNull
    private ActionType actionType;

    @Builder(builderMethodName = "applicationClientBalanceRequestBuilder")
    public ApplicationClientBalanceRequest(Long id, MoneyUnit actualMoneyUnit, BigDecimal actualAmount, BigDecimal totalAmount,
                                           MoneyUnit convertMoneyUnit, BigDecimal currency, BigDecimal convertAmount,
                                           String description, Long clientId, ActionType actionType) {
        super(id, actualMoneyUnit, actualAmount, totalAmount, convertMoneyUnit, currency, convertAmount, description);
        this.clientId = clientId;
        this.actionType = actionType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        ApplicationClientBalanceRequest that = (ApplicationClientBalanceRequest) o;
        return Objects.equals(clientId, that.clientId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), clientId);
    }
}
