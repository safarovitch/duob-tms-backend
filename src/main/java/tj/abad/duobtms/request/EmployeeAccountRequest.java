package tj.abad.duobtms.request;

import lombok.Data;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.EmployeeAccountType;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.dto.AbstractDto;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class EmployeeAccountRequest extends AbstractDto {
    private Long employeeId;
    private String imagePath;
    private EmployeeAccountType type;
    private MoneyUnit moneyUnit;
    private BigDecimal amount;
    private String description;
}
