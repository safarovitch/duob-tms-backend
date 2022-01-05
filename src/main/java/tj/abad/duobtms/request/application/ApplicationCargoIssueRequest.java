package tj.abad.duobtms.request.application;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import tj.abad.duobtms.database.model.application.ApplicationStatus;

import java.math.BigDecimal;

@Data
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ApplicationCargoIssueRequest {
    @EqualsAndHashCode.Include
    private String id;
    private boolean deleted;
    private Long createdById;
    private Long clientId;
    private BigDecimal amount;
    private String numberVehicle;
    private ApplicationStatus status;
    private boolean credit;
}
