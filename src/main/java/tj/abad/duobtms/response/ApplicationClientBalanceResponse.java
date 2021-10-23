package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import tj.abad.duobtms.database.model.application.ApplicationStatus;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.dto.ClientOptionDto;
import tj.abad.duobtms.dto.EmployeeOptionDto;
import tj.abad.duobtms.request.application.ActionType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ApplicationClientBalanceResponse {
    @EqualsAndHashCode.Include
    private Long id;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime createdDate;
    @JsonFormat(pattern = "dd.MM.yyyy")
    private LocalDateTime updatedDate;
    private EmployeeOptionDto createdBy;
    private String cashierName;
    private ClientOptionDto client;
    private boolean adminApproval;
    private String description;

    @Builder(builderMethodName = "applicationClientBalanceResponseBuilder")
    public ApplicationClientBalanceResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate,
                                            EmployeeOptionDto createdBy, String cashierName, ClientOptionDto client, BigDecimal totalUSD, String images, ApplicationStatus applicationStatus, ActionType actionType,
                                            boolean adminApproval, String description) {
        this.id = id;
        this.createdDate = createdDate;
        this.updatedDate = updatedDate;
        this.createdBy = createdBy;
        this.cashierName = cashierName;
        this.client = client;
        this.adminApproval = adminApproval;
        this.description = description;
    }
}
