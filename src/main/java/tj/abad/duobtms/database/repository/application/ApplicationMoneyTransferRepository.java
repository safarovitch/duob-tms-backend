package tj.abad.duobtms.database.repository.application;

import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.application.ApplicationMoneyTransfer;
import tj.abad.duobtms.database.projection.TotalTransactionProjection;

import java.time.LocalDateTime;

//@Repository
public interface ApplicationMoneyTransferRepository extends ApplicationBasedRepository<ApplicationMoneyTransfer> {
    @Query("select sum( case when (amt.delivered = true and amt.toWarehouse.id = :inWarehouse) then amt.actualAmount else 0 end ) as actualAmountIncome, " +
            "sum( case when (amt.amountOnRoad is not null and amt.inWarehouse.id = :inWarehouse) then amt.actualAmount else 0 end ) as actualAmountOutcome from ApplicationMoneyTransfer amt " +
            "where ((amt.amountOnRoad is not null and amt.inWarehouse.id= :inWarehouse) or (amt.status='PAID' and amt.toWarehouse.id= :inWarehouse)) and (amt.updatedDate >= :from and amt.updatedDate <= :to)")
    TotalTransactionProjection getTotalBalance(LocalDateTime from, LocalDateTime to, Long inWarehouse);
}
