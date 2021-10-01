package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.Status;
import tj.abad.duobtms.dto.ArticleDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class IncomeApplicationArticleResponse {
    private Long id;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime createdDate;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime updatedDate;
    private String casherName;
    private String employeeName;
    private ArticleDto article;
    private BigDecimal amount;
    private MoneyUnit moneyUnit;
    private String imagePath;
    private Status status;
    private String description;

    @Builder(builderMethodName = "incomeApplicationArticleResponseBuilder")
    public IncomeApplicationArticleResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String casherName,
                                            String employeeName, ArticleDto article, BigDecimal amount, MoneyUnit moneyUnit,
                                            String imagePath, Status status, String description) {
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.casherName = casherName;
        this.employeeName = employeeName;
        this.article = article;
        this.amount = amount;
        this.moneyUnit = moneyUnit;
        this.imagePath = imagePath;
        this.status = status;
        this.description = description;
    }
}
