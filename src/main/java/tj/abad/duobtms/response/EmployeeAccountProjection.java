package tj.abad.duobtms.response;

import org.springframework.beans.factory.annotation.Value;
import tj.abad.duobtms.database.model.MoneyUnit;

import java.math.BigDecimal;


public interface EmployeeAccountProjection {
    Long getId();

    String getName();

    BigDecimal getBalanceUSD();

    BigDecimal getSecondaryBalance();

    @Value("#{target.warehouse!=null ? target.warehouse.secondaryMoneyUnit : null}")
    MoneyUnit getSecondaryMoneyUnit();

    @Value(value = "#{@employeeUtils.getCountOfUncheckedApplications(target.employeeAccounts)}")
    Long getCountOfUncheckedApplications();
}

