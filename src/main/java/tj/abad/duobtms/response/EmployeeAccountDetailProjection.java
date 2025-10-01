package tj.abad.duobtms.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.springframework.beans.factory.annotation.Value;
import tj.abad.duobtms.database.model.EmployeeAccountType;
import tj.abad.duobtms.database.model.MoneyUnit;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface EmployeeAccountDetailProjection {
    Long getId();

    @Value(value = "#{target.employee.name}")
    String getEmployeeName();

    @Value(value = "#{target.createdBy.name}")
    String getCreatedByName();

    EmployeeAccountType getType();

    MoneyUnit getActualMoneyUnit();

    BigDecimal getActualAmount();

    MoneyUnit getConvertMoneyUnit();

    BigDecimal getConvertAmount();

    BigDecimal getCurrency();

    BigDecimal getTotalAmount();

    @Value(value = "#{target.imagePath}")
    String getFilePath();

    String getDescription();

    boolean getCashierConfirmation();

    boolean getAdminConfirmation();

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    LocalDateTime getUpdatedDate();
}
