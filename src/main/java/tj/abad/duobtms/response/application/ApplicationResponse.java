package tj.abad.duobtms.response.application;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.application.ApplicationStatus;
import tj.abad.duobtms.dto.EmployeeOptionDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApplicationResponse {
    @EqualsAndHashCode.Include
    private Long id;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime createdDate;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime updatedDate;
    private EmployeeOptionDto createdBy;
    private String cashierName;
    private ApplicationStatus status;
    private boolean adminApproval;
    private String description;
    private MoneyUnit actualMoneyUnit;
    private BigDecimal actualAmount;
    private BigDecimal totalAmount;
    private MoneyUnit convertMoneyUnit;
    private BigDecimal currency;
    private BigDecimal convertAmount;
    private String images;

    @Builder(builderMethodName = "applicationResponseBuilder")
    public ApplicationResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate, EmployeeOptionDto createdBy, String cashierName,
                               ApplicationStatus status, boolean adminApproval, String description, MoneyUnit actualMoneyUnit,
                               BigDecimal actualAmount, BigDecimal totalAmount, MoneyUnit convertMoneyUnit, BigDecimal currency,
                               BigDecimal convertAmount, String images) {
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.createdBy = createdBy;
        this.cashierName = cashierName;
        this.status = status;
        this.adminApproval = adminApproval;
        this.description = description;
        this.actualMoneyUnit = actualMoneyUnit;
        this.actualAmount = actualAmount;
        this.totalAmount = totalAmount;
        this.convertMoneyUnit = convertMoneyUnit;
        this.currency = currency;
        this.convertAmount = convertAmount;
        this.images = images;
    }
}
