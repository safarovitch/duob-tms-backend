package tj.abad.duobtms.database.repository.application;

import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.application.ApplicationArticle;
import tj.abad.duobtms.database.projection.TotalTransactionProjection;

import java.time.LocalDateTime;

//@Repository
public interface ApplicationArticleRepository extends ApplicationBasedRepository<ApplicationArticle> {
    @Query("select sum( case when aa.type='INCOME' then aa.actualAmount else 0 end ) as actualAmountIncome, " +
            "sum( case when aa.type='INCOME' then aa.convertAmount else 0 end ) as convertAmountIncome," +
            "aa.convertMoneyUnit as convertMoneyUnit from ApplicationArticle aa " +
            "where aa.status='PAID' and aa.inWarehouse.id= :inWarehouse and (aa.updatedDate >= :from and aa.updatedDate <= :to)" +
            "group by aa.inWarehouse, aa.convertMoneyUnit")
    TotalTransactionProjection getTotalBalanceIncome(LocalDateTime from, LocalDateTime to, Long inWarehouse);

    @Query("select sum( case when aa.type='OUTCOME' then aa.actualAmount else 0 end ) as actualAmountOutcome, " +
            "sum( case when aa.type='OUTCOME' then aa.convertAmount else 0 end ) as convertAmountOutcome," +
            "aa.convertMoneyUnit as convertMoneyUnit from ApplicationArticle aa " +
            "where aa.status='PAID' and aa.inWarehouse.id= :inWarehouse and (aa.updatedDate >= :from and aa.updatedDate <= :to)" +
            "group by aa.inWarehouse, aa.convertMoneyUnit")
    TotalTransactionProjection getTotalBalanceOutcome(LocalDateTime from, LocalDateTime to, Long inWarehouse);
}
