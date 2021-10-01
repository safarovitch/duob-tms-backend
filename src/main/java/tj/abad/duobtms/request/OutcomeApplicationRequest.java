package tj.abad.duobtms.request;

import lombok.Builder;
import lombok.Data;
import tj.abad.duobtms.database.model.MoneyUnit;

import java.math.BigDecimal;

@Data
public class OutcomeApplicationRequest {
    private Long id;
    private Long employeeId;
    private BigDecimal amount;
    private Long articleId;
    private MoneyUnit moneyUnit;
    private String description;

    @Builder(builderMethodName = "outcomeApplicationRequestBuilder")
    public OutcomeApplicationRequest(Long id, Long employeeId, BigDecimal amount, Long articleId, MoneyUnit moneyUnit, String description) {
        this.id = id;
        this.employeeId = employeeId;
        this.amount = amount;
        this.articleId = articleId;
        this.moneyUnit = moneyUnit;
        this.description = description;
    }
}
