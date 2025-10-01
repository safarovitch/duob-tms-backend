package tj.abad.duobtms.database.projection;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.beans.factory.annotation.Value;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface ClientCreditHistoryProjection {
    Long getId();

    BigDecimal getAmount();

    @Value(value = "#{target.createdBy.name}")
    String getCreatedBy();

    @JsonFormat(pattern = "dd.MM.yyyy")
    LocalDateTime getCreatedDate();
}
