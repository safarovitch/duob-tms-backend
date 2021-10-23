package tj.abad.duobtms.request.application;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.MoneyUnit;

import javax.validation.constraints.NotNull;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class ApplicationArticleInRequest extends ApplicationRequest {
    @NotNull
    private Long articleId;

    @Builder(builderMethodName = "applicationArticleInRequestBuilder")
    public ApplicationArticleInRequest(Long id, MoneyUnit actualMoneyUnit, BigDecimal actualAmount, boolean convert,
                                       MoneyUnit convertMoneyUnit, BigDecimal currency, BigDecimal convertAmount,
                                       String description, Long articleId) {
        super(id, actualMoneyUnit, actualAmount, convert, convertMoneyUnit, currency, convertAmount, description);
        this.articleId = articleId;
    }
}
