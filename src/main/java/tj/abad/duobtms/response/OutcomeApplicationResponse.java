package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;
import tj.abad.duobtms.database.model.ApplicationStatus;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.dto.EmployeeOptionDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class OutcomeApplicationResponse {
    private Long id;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime createdDate;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime updatedDate;
    private String cashierName;
    private EmployeeOptionDto employee;
    private EmployeeOptionDto createdBy;
    private String articleName;
    private BigDecimal amount;
    private MoneyUnit moneyUnit;
    private String images;
    private String description;
    private ApplicationStatus applicationStatus;
    private boolean adminApproval;

    @Builder(builderMethodName = "outcomeApplicationResponseBuilder")
    public OutcomeApplicationResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, String cashierName,
                                      EmployeeOptionDto employee, EmployeeOptionDto createdBy, String articleName, BigDecimal amount, MoneyUnit moneyUnit,
                                      String images, String description, ApplicationStatus applicationStatus, boolean adminApproval) {
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.cashierName = cashierName;
        this.employee = employee;
        this.createdBy = createdBy;
        this.articleName = articleName;
        this.amount = amount;
        this.moneyUnit = moneyUnit;
        this.images = images;
        this.description = description;
        this.applicationStatus = applicationStatus;
        this.adminApproval = adminApproval;
    }
}
