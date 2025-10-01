package tj.abad.duobtms.response;

import lombok.Data;
import tj.abad.duobtms.database.projection.ClientReconciliationProjection;

import java.math.BigDecimal;

@Data
public class ClientReconciliationProjectionImpl {
    private String date;
    private BigDecimal outcome;
    private Double income;
    private Double incomeQuantity;
    private Double outcomeQuantity;
    private Double discount;
    private Double discountQuantity;
    private Double balance = 0.0;
    private Double balanceQuantity = 0.0;

    public ClientReconciliationProjectionImpl(ClientReconciliationProjection projection) {
        this.date = projection.getDate();
        this.outcome = projection.getOutcome();
        this.income = projection.getIncome();
        this.incomeQuantity = projection.getIncomeQuantity();
        this.outcomeQuantity = projection.getOutcomeQuantity();
        this.discount = projection.getDiscount();
        this.discountQuantity = projection.getDiscountQuantity();
    }


}

