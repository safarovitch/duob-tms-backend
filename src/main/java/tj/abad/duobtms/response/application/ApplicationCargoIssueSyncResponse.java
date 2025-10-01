package tj.abad.duobtms.response.application;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tj.abad.duobtms.database.model.application.ApplicationStatus;

import java.math.BigDecimal;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
public class ApplicationCargoIssueSyncResponse {
    private String id;
    private boolean deleted;
    private Long createdById;
    private Long clientId;
    private BigDecimal amount;
    private String numberVehicle;
    private ApplicationStatus status;
    private Long syncDate;
    private boolean archived;

    @Builder(builderMethodName = "applicationCargoIssueSyncResponseBuilder")
    public ApplicationCargoIssueSyncResponse(String id, boolean deleted, Long createdById, Long clientId, BigDecimal amount,
                                             String numberVehicle, ApplicationStatus status, Long syncDate, boolean archived) {
        this.id = id;
        this.deleted = deleted;
        this.createdById = createdById;
        this.clientId = clientId;
        this.amount = amount;
        this.status = status;
        this.numberVehicle = numberVehicle;
        this.syncDate = syncDate;
        this.archived = archived;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ApplicationCargoIssueSyncResponse that = (ApplicationCargoIssueSyncResponse) o;
        return Objects.equals(id, that.id) && Objects.equals(createdById, that.createdById);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, createdById);
    }
}
