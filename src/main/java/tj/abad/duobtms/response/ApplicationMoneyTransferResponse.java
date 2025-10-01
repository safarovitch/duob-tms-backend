package tj.abad.duobtms.response;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.application.ApplicationStatus;
import tj.abad.duobtms.dto.EmployeeOptionDto;
import tj.abad.duobtms.dto.WarehouseOptionDto;
import tj.abad.duobtms.response.application.ApplicationResponse;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
public class ApplicationMoneyTransferResponse extends ApplicationResponse {
    private EmployeeOptionDto fromCashier;
    private EmployeeOptionDto toCashier;
    private WarehouseOptionDto fromWarehouse;
    private WarehouseOptionDto toWarehouse;

    @Builder(builderMethodName = "applicationMoneyTransferResponseBuilder")
    public ApplicationMoneyTransferResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate,
                                            EmployeeOptionDto createdBy, String cashierName, ApplicationStatus status,
                                            boolean adminApproval, String description, MoneyUnit actualMoneyUnit,
                                            BigDecimal actualAmount, BigDecimal totalAmount, MoneyUnit convertMoneyUnit,
                                            BigDecimal currency, BigDecimal convertAmount, String images,
                                            EmployeeOptionDto fromCashier, EmployeeOptionDto toCashier,
                                            WarehouseOptionDto fromWarehouse, WarehouseOptionDto toWarehouse) {
        super(id, createdDate, updatedDate, createdBy, cashierName, status, adminApproval, description, actualMoneyUnit,
                actualAmount, totalAmount, convertMoneyUnit, currency, convertAmount, images);
        this.fromCashier = fromCashier;
        this.toCashier = toCashier;
        this.fromWarehouse = fromWarehouse;
        this.toWarehouse = toWarehouse;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return super.equals(o);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }
}
