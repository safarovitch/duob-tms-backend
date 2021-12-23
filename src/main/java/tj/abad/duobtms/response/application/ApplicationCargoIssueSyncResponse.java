package tj.abad.duobtms.response.application;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.application.ApplicationStatus;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ApplicationCargoIssueSyncResponse {
    @EqualsAndHashCode.Include
    private String id;
    private boolean deleted;
    private Long createdById;
    private Long clientId;
    private BigDecimal amount;
    private String numberVehicle;
    private ApplicationStatus status;
    private Long syncDate;

    @Builder(builderMethodName = "applicationCargoIssueSyncResponseBuilder")
    public ApplicationCargoIssueSyncResponse(String id, boolean deleted, Long createdById, Long clientId, BigDecimal amount,
                                             String numberVehicle, ApplicationStatus status, Long syncDate) {
        this.id = id;
        this.deleted = deleted;
        this.createdById = createdById;
        this.clientId = clientId;
        this.amount = amount;
        this.status = status;
        this.numberVehicle = numberVehicle;
        this.syncDate = syncDate;
    }
}
