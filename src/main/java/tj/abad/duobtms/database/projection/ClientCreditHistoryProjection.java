package tj.abad.duobtms.database.projection;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface ClientCreditHistoryProjection {
    Long getId();

    BigDecimal getAmount();

    @JsonFormat(pattern = "dd.MM.yyyy")
    LocalDateTime getCreatedDate();
}
