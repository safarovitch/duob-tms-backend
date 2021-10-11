package tj.abad.duobtms.request;

import lombok.Builder;
import lombok.Data;
import tj.abad.duobtms.database.model.MoneyUnit;

import java.math.BigDecimal;

@Data
public class IncomeApplicationArticleRequest {
    private Long id;
    private BigDecimal amount;
    private MoneyUnit moneyUnit;
    private Long articleId;
    private String description;

    @Builder(builderMethodName = "incomeApplicationArticleRequestBuilder")
    public IncomeApplicationArticleRequest(BigDecimal amount, MoneyUnit moneyUnit, Long articleId, String description) {
        this.amount = amount;
        this.moneyUnit = moneyUnit;
        this.articleId = articleId;
        this.description = description;
    }
}
