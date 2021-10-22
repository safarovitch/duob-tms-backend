package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import tj.abad.duobtms.database.model.ApplicationStatus;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.dto.ClientOptionDto;
import tj.abad.duobtms.dto.EmployeeOptionDto;
import tj.abad.duobtms.request.ActionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class IncomeApplicationBalanceClientResponse {
    @EqualsAndHashCode.Include
    private Long id;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime createdDate;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime updatedDate;
    private EmployeeOptionDto createdBy;
    private String cashierName;
    private ClientOptionDto client;
    private String employeeName;
    private BigDecimal amount;
    private MoneyUnit moneyUnit;
    private BigDecimal currency;
    private BigDecimal totalUSD;
    private String images;
    private ApplicationStatus applicationStatus;
    private ActionType actionType;
    private boolean adminApproval;
    private String description;

    @Builder(builderMethodName = "incomeApplicationResponseBuilder")
    public IncomeApplicationBalanceClientResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate,
                                                  EmployeeOptionDto createdBy, String cashierName, ClientOptionDto client, String employeeName,
                                                  BigDecimal amount, MoneyUnit moneyUnit, BigDecimal currency,
                                                  BigDecimal totalUSD, String images, ApplicationStatus applicationStatus, ActionType actionType,
                                                  boolean adminApproval, String description) {
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.createdBy = createdBy;
        this.cashierName = cashierName;
        this.client = client;
        this.employeeName = employeeName;
        this.amount = amount;
        this.moneyUnit = moneyUnit;
        this.currency = currency;
        this.totalUSD = totalUSD;
        this.images = images;
        this.applicationStatus = applicationStatus;
        this.actionType = actionType;
        this.adminApproval = adminApproval;
        this.description = description;
    }
}
