package tj.abad.duobtms.database.projection;

import org.springframework.beans.factory.annotation.Value;

import java.math.BigDecimal;

public interface RoadWithBalanceResponse {
    Long getId();

    @Value(value = "#{@roadUtils.roadWithId(target.id, target.road)}")
    String getRoadWithId();

    @Value(value = "#{!target.privateTruck ? target.truck.driver.name : 'Частная'}")
    String getDriverName();

    @Value(value = "#{@roadUtils.getIncomeBalanceTjs(target)}")
    BigDecimal getIncomeBalanceTjs();

    @Value(value = "#{@roadUtils.getIncomeBalanceUsd(target)}")
    BigDecimal getIncomeBalanceUsd();

    @Value(value = "#{@roadUtils.getOutcomeBalanceTjs(target)}")
    BigDecimal getOutcomeBalanceTjs();

    @Value(value = "#{@roadUtils.getOutcomeBalanceUsd(target)}")
    BigDecimal getOutcomeBalanceUsd();
}
