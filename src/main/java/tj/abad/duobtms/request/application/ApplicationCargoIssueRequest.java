package tj.abad.duobtms.request.application;

import lombok.*;
import tj.abad.duobtms.database.model.application.ApplicationStatus;

import java.math.BigDecimal;
import java.util.Objects;

@Getter
@Setter
public class ApplicationCargoIssueRequest {
    private String id;
    private boolean deleted;
    private Long createdById;
    private Long clientId;
    private BigDecimal amount;
    private String numberVehicle;
    private ApplicationStatus status;
    private boolean credit;

    @Builder(builderMethodName = "applicationCargoIssueRequestBuilder")
    public ApplicationCargoIssueRequest(String id, boolean deleted, Long createdById, Long clientId, BigDecimal amount,
                                        String numberVehicle, ApplicationStatus status, boolean credit) {
        this.id = id;
        this.deleted = deleted;
        this.createdById = createdById;
        this.clientId = clientId;
        this.amount = amount;
        this.numberVehicle = numberVehicle;
        this.status = status;
        this.credit = credit;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ApplicationCargoIssueRequest that = (ApplicationCargoIssueRequest) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
