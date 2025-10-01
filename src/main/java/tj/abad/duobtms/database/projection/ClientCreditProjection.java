package tj.abad.duobtms.database.projection;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.beans.factory.annotation.Value;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface ClientCreditProjection {
    Long getId();

    @JsonFormat(pattern = "dd.MM.yyyy")
    LocalDateTime getCreatedDate();

    @Value(value = "#{target.warehouse.name}")
    String getWarehouseName();

    @Value(value = "#{target.createdBy.name}")
    String getCreatedBy();

    BigDecimal getAmount();

    @Value(value = "#{target.balance != null ? target.balance : 0.0}")
    BigDecimal getBalance();

    String getDescription();

    boolean isAdminApproval();

    boolean isCashierApproval();
}
