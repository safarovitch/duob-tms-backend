package tj.abad.duobtms.response.application;

import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.application.ApplicationStatus;
import tj.abad.duobtms.dto.CargoDetailsDto;
import tj.abad.duobtms.dto.ClientOptionDto;
import tj.abad.duobtms.dto.EmployeeOptionDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
public class ApplicationCargoIssueResponse extends ApplicationResponse {
    private String numberVehicle;
    private ClientOptionDto client;
    private EmployeeOptionDto approvalBy;
    private List<CargoDetailsDto> cargos;
    private boolean credit;
    private String uuid;

    @Builder(builderMethodName = "applicationCargoIssueResponseBuilder")
    public ApplicationCargoIssueResponse(Long id, LocalDateTime createdDate, LocalDateTime updatedDate,
                                         EmployeeOptionDto createdBy, String cashierName, ApplicationStatus status,
                                         boolean adminApproval, String description, MoneyUnit actualMoneyUnit,
                                         BigDecimal actualAmount, BigDecimal totalAmount, MoneyUnit convertMoneyUnit,
                                         BigDecimal currency, BigDecimal convertAmount, String images, String numberVehicle, ClientOptionDto client, EmployeeOptionDto approvalBy,
                                         List<CargoDetailsDto> cargos, boolean credit, String uuid) {
        super(id, createdDate, updatedDate, createdBy, cashierName, status, adminApproval, description,
                actualMoneyUnit, actualAmount, totalAmount, convertMoneyUnit, currency, convertAmount, images);
        this.numberVehicle = numberVehicle;
        this.client = client;
        this.approvalBy = approvalBy;
        this.cargos = cargos;
        this.credit = credit;
        this.uuid = uuid;
    }
}
