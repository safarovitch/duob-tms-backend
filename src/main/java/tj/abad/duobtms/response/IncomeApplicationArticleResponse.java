package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;
import tj.abad.duobtms.database.model.ApplicationStatus;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.dto.ArticleDto;
import tj.abad.duobtms.dto.EmployeeOptionDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class IncomeApplicationArticleResponse {
    private Long id;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime createdDate;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime updatedDate;
    private String cashierName;
    private EmployeeOptionDto createdBy;
    private ArticleDto article;
    private BigDecimal amount;
    private MoneyUnit moneyUnit;
    private String images;
    private ApplicationStatus applicationStatus;
    private boolean adminApproval;
    private String description;

    @Builder(builderMethodName = "incomeApplicationArticleResponseBuilder")
    public IncomeApplicationArticleResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String cashierName,
                                            EmployeeOptionDto createdBy, ArticleDto article, BigDecimal amount, MoneyUnit moneyUnit,
                                            String images, ApplicationStatus applicationStatus, boolean adminApproval, String description) {
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.cashierName = cashierName;
        this.createdBy = createdBy;
        this.article = article;
        this.amount = amount;
        this.moneyUnit = moneyUnit;
        this.images = images;
        this.applicationStatus = applicationStatus;
        this.adminApproval = adminApproval;
        this.description = description;
    }
}
