package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;
import tj.abad.duobtms.database.model.ApplicationStatus;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.dto.EmployeeOptionDto;
import tj.abad.duobtms.dto.WarehouseOptionDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class OutcomeApplicationTransferWarehouseResponse {
    private Long id;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime createdDate;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime updatedDate;
    private EmployeeOptionDto fromCashier;
    private String toCashierName;
    private EmployeeOptionDto createdBy;
    private BigDecimal amount;
    private WarehouseOptionDto toWarehouse;
    private MoneyUnit moneyUnit;
    private String images;
    private String description;
    private ApplicationStatus applicationStatus;
    private boolean adminApproval;

    @Builder(builderMethodName = "outcomeApplicationTransferWarehouseResponseBuilder")
    public OutcomeApplicationTransferWarehouseResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate,
                                                       EmployeeOptionDto fromCashier, String toCashierName, EmployeeOptionDto createdBy,
                                                       BigDecimal amount, WarehouseOptionDto toWarehouse,
                                                       MoneyUnit moneyUnit, String images, String description, ApplicationStatus applicationStatus, boolean adminApproval) {
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.fromCashier = fromCashier;
        this.toCashierName = toCashierName;
        this.createdBy = createdBy;
        this.amount = amount;
        this.toWarehouse = toWarehouse;
        this.moneyUnit = moneyUnit;
        this.images = images;
        this.description = description;
        this.applicationStatus = applicationStatus;
        this.adminApproval = adminApproval;
    }
}
