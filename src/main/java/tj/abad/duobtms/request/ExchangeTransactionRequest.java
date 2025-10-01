package tj.abad.duobtms.request;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import tj.abad.duobtms.database.model.MoneyUnit;

import java.math.BigDecimal;

@Getter
@Setter
public class ExchangeTransactionRequest {

    private MoneyUnit actualMoneyUnit;

    private BigDecimal actualAmount;

    private BigDecimal currency;

    private MoneyUnit convertMoneyUnit;

    private BigDecimal convertAmount;

    private String description;

    @Builder(builderMethodName = "exchangeTransactionRequestBuilder")
    public ExchangeTransactionRequest(MoneyUnit actualMoneyUnit, BigDecimal actualAmount, BigDecimal currency,
                                      MoneyUnit convertMoneyUnit, BigDecimal convertAmount, String description) {
        this.actualMoneyUnit = actualMoneyUnit;
        this.actualAmount = actualAmount;
        this.currency = currency;
        this.convertMoneyUnit = convertMoneyUnit;
        this.convertAmount = convertAmount;
        this.description = description;
    }
}
