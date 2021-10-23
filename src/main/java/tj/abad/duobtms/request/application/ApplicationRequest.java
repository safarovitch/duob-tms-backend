package tj.abad.duobtms.request.application;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import tj.abad.duobtms.database.model.MoneyUnit;

import java.math.BigDecimal;
@Data
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class ApplicationRequest {
    @EqualsAndHashCode.Include
    private Long id;
    private MoneyUnit actualMoneyUnit;
    private BigDecimal actualAmount;
    private boolean convert;
    private MoneyUnit convertMoneyUnit;
    private BigDecimal currency;
    private BigDecimal convertAmount;
    private String description;
}
