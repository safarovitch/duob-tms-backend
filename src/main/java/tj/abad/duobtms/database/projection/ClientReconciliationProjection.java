package tj.abad.duobtms.database.projection;

import lombok.Data;

import java.math.BigDecimal;

public interface ClientReconciliationProjection {
    String getDate();
    Double getIncome();
    Double getIncomeQuantity();
    BigDecimal getOutcome();
    Double getOutcomeQuantity();
    Double getDiscount();
    Double getDiscountQuantity();
}
