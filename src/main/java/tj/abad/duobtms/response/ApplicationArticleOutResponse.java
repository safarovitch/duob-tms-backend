package tj.abad.duobtms.response;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.application.ApplicationStatus;
import tj.abad.duobtms.dto.ArticleDto;
import tj.abad.duobtms.dto.EmployeeOptionDto;
import tj.abad.duobtms.response.application.ApplicationResponse;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class ApplicationArticleOutResponse extends ApplicationResponse {
    private ArticleDto article;
    private EmployeeOptionDto employee;

    @Builder(builderMethodName = "applicationArticleOutResponseBuilder")
    public ApplicationArticleOutResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, EmployeeOptionDto createdBy,
                                         String cashierName, ApplicationStatus status, boolean adminApproval,
                                         String description, MoneyUnit actualMoneyUnit, BigDecimal actualAmount,
                                         BigDecimal totalAmount, MoneyUnit convertMoneyUnit, BigDecimal currency,
                                         BigDecimal convertAmount, String images, ArticleDto article, EmployeeOptionDto employee) {
        super(id, createdDate, updatedDate, createdBy, cashierName, status, adminApproval, description, actualMoneyUnit,
                actualAmount, totalAmount, convertMoneyUnit, currency, convertAmount,images);
        this.article = article;
        this.employee = employee;
    }
}
