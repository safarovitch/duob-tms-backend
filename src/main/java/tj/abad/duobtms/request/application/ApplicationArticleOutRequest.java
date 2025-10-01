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
public class ApplicationArticleOutRequest extends ApplicationRequest {
    @NotNull
    private Long employeeId;
    @NotNull
    private Long articleId;

    @Builder(builderMethodName = "outcomeApplicationRequestBuilder")
    public ApplicationArticleOutRequest(Long id, MoneyUnit actualMoneyUnit, BigDecimal actualAmount, BigDecimal totalAmount,
                                        MoneyUnit convertMoneyUnit, BigDecimal currency, BigDecimal convertAmount,
                                        String description, Long employeeId, Long articleId) {
        super(id, actualMoneyUnit, actualAmount, totalAmount, convertMoneyUnit, currency, convertAmount, description);
        this.employeeId = employeeId;
        this.articleId = articleId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        ApplicationArticleOutRequest that = (ApplicationArticleOutRequest) o;
        return Objects.equals(employeeId, that.employeeId) && Objects.equals(articleId, that.articleId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), employeeId, articleId);
    }
}
