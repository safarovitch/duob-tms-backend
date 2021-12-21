package tj.abad.duobtms.request.application;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.application.ApplicationStatus;
import tj.abad.duobtms.dto.CargoDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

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
    private ApplicationStatus status;
}
