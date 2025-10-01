package tj.abad.duobtms.database.repository.application;

import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.application.ApplicationClientBalance;
import tj.abad.duobtms.database.projection.TotalTransactionProjection;

import java.time.LocalDateTime;

public interface ApplicationClientBalanceRepository extends ApplicationBasedRepository<ApplicationClientBalance> {
    @Query("select sum( case when acb.type='INCOME' then acb.actualAmount else 0 end ) as actualAmountIncome, " +
            "sum( case when acb.type='INCOME' then acb.convertAmount else 0 end ) as convertAmountIncome," +
            "sum( case when acb.type='OUTCOME' then acb.actualAmount else 0 end ) as actualAmountOutcome," +
            "sum( case when acb.type='OUTCOME' then acb.convertAmount else 0 end ) as convertAmountOutcome, " +
            "acb.convertMoneyUnit as convertMoneyUnit from ApplicationClientBalance acb " +
            "where acb.status='PAID' and acb.inWarehouse.id= :inWarehouse and (acb.updatedDate >= :from and acb.updatedDate <= :to)" +
            "group by acb.inWarehouse, acb.convertMoneyUnit")
    TotalTransactionProjection getTotalBalance(LocalDateTime from, LocalDateTime to, Long inWarehouse);
}
