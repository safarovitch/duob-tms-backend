package tj.abad.duobtms.database.projection;

import com.fasterxml.jackson.annotation.JsonInclude;
import tj.abad.duobtms.database.model.MoneyUnit;

import java.math.BigDecimal;

@JsonInclude(JsonInclude.Include.NON_NULL)
public interface TotalTransactionProjection {
    BigDecimal getActualAmountIncome();

    BigDecimal getConvertAmountIncome();

    BigDecimal getActualAmountOutcome();

    BigDecimal getConvertAmountOutcome();

    MoneyUnit getConvertMoneyUnit();
}
