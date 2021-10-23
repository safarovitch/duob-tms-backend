package tj.abad.duobtms.request.application;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import tj.abad.duobtms.database.model.application.ApplicationStatus;
import tj.abad.duobtms.dto.CargoDto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Setter
@Getter
@Builder
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ApplicationCargoIssueRequest {
    @EqualsAndHashCode.Include
    private String id;
    private boolean deleted;
    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    private LocalDateTime createdDate;
    @JsonFormat(pattern = "dd.MM.yyyy HH:mm")
    private LocalDateTime updatedDate;
    @EqualsAndHashCode.Include
    private Long syncDate;
    private Long createdById;
    private Long clientId;
    private BigDecimal amount;
    private ApplicationStatus applicationStatus;
    private List<CargoDto> cargos;


}
