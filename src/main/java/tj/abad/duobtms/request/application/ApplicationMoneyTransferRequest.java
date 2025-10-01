package tj.abad.duobtms.request.application;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tj.abad.duobtms.database.model.MoneyUnit;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
public class ApplicationMoneyTransferRequest extends ApplicationRequest {
    @NotNull
    private Long toWarehouseId;

    @Builder(builderMethodName = "applicationMoneyTransferRequestBuilder")
    public ApplicationMoneyTransferRequest(Long id, MoneyUnit actualMoneyUnit, BigDecimal actualAmount, BigDecimal totalAmount,
                                           MoneyUnit convertMoneyUnit, BigDecimal currency, BigDecimal convertAmount,
                                           String description, Long toWarehouseId) {
        super(id, actualMoneyUnit, actualAmount, totalAmount, convertMoneyUnit, currency, convertAmount, description);
        this.toWarehouseId = toWarehouseId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        ApplicationMoneyTransferRequest that = (ApplicationMoneyTransferRequest) o;
        return Objects.equals(toWarehouseId, that.toWarehouseId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), toWarehouseId);
    }
}
