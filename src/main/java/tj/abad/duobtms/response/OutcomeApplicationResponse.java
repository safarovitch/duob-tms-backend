package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.Status;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class OutcomeApplicationResponse {
    private Long id;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime createdDate;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime updatedDate;
    private String casherName;
    private String employeeName;
    private String createdBy;
    private String articleName;
    private BigDecimal amount;
    private MoneyUnit moneyUnit;
    private String imagePath;
    private String description;
    private Status status;

    @Builder(builderMethodName = "outcomeApplicationResponseBuilder")
    public OutcomeApplicationResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String casherName,
                                      String employeeName, String createdBy, String articleName, BigDecimal amount, MoneyUnit moneyUnit,
                                      String imagePath, String description, Status status) {
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.casherName = casherName;
        this.employeeName = employeeName;
        this.createdBy = createdBy;
        this.articleName = articleName;
        this.amount = amount;
        this.moneyUnit = moneyUnit;
        this.imagePath = imagePath;
        this.description = description;
        this.status = status;
    }
}
