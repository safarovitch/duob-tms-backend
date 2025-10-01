package tj.abad.duobtms.request;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import tj.abad.duobtms.database.model.EmployeeAccountType;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.dto.AbstractDto;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
public class EmployeeAccountRequest extends AbstractDto {
    private Long employeeId;
    private String imagePath;
    private EmployeeAccountType type;
    private MoneyUnit actualMoneyUnit;
    private BigDecimal actualAmount;
    private BigDecimal totalAmount;
    private MoneyUnit convertMoneyUnit;
    private BigDecimal currency;
    private BigDecimal convertAmount;
    private String description;

}
