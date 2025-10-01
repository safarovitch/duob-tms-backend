package tj.abad.duobtms.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.application.ApplicationStatus;
import tj.abad.duobtms.dto.ClientOptionDto;
import tj.abad.duobtms.dto.EmployeeOptionDto;
import tj.abad.duobtms.request.application.ActionType;
import tj.abad.duobtms.response.application.ApplicationResponse;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
public class ApplicationClientBalanceResponse extends ApplicationResponse {
    private ClientOptionDto client;
    private ActionType actionType;

    @Builder(builderMethodName = "applicationClientBalanceResponseBuilder")
    public ApplicationClientBalanceResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate,
                                            EmployeeOptionDto createdBy, String cashierName, ApplicationStatus status, boolean adminApproval,
                                            String description, MoneyUnit actualMoneyUnit, BigDecimal actualAmount,
                                            BigDecimal totalAmount, MoneyUnit convertMoneyUnit, BigDecimal currency,
                                            BigDecimal convertAmount, String images, ClientOptionDto client, ActionType actionType) {
        super(id, createdDate, updatedDate, createdBy, cashierName, status, adminApproval, description, actualMoneyUnit, actualAmount,
                totalAmount, convertMoneyUnit, currency, convertAmount, images);
        this.client = client;
        this.actionType = actionType;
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
