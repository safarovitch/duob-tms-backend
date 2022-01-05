package tj.abad.duobtms.response;

import org.springframework.beans.factory.annotation.Value;

import java.math.BigDecimal;


public interface EmployeeAccountProjection {
    Long getId();

    String getName();

    BigDecimal getBalanceUSD();

    BigDecimal getSecondaryBalance();

    @Value(value = "#{@employeeUtils.getCountOfUncheckedApplications(target.employeeAccounts)}")
    Long getCountOfUncheckedApplications();
}

