package tj.abad.duobtms.request.application;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tj.abad.duobtms.database.model.MoneyUnit;

import java.math.BigDecimal;
import java.util.Objects;

@Setter
@Getter
@NoArgsConstructor
public class ApplicationRequest {
    private Long id;
    private MoneyUnit actualMoneyUnit;
    private BigDecimal actualAmount;
    private BigDecimal totalAmount;
    private MoneyUnit convertMoneyUnit;
    private BigDecimal currency;
    private BigDecimal convertAmount;
    private String description;

    @Builder(builderMethodName = "applicationRequestBuilder")
    public ApplicationRequest(Long id, MoneyUnit actualMoneyUnit, BigDecimal actualAmount, BigDecimal totalAmount,
                              MoneyUnit convertMoneyUnit, BigDecimal currency, BigDecimal convertAmount, String description) {
        this.id = id;
        this.actualMoneyUnit = actualMoneyUnit;
        this.actualAmount = actualAmount;
        this.totalAmount = totalAmount;
        this.convertMoneyUnit = convertMoneyUnit;
        this.currency = currency;
        this.convertAmount = convertAmount;
        this.description = description;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ApplicationRequest that = (ApplicationRequest) o;
        return Objects.equals(id, that.id) && Objects.equals(totalAmount, that.totalAmount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, totalAmount);
    }

}
