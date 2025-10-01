package tj.abad.duobtms.database.repository.application;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.Road;
import tj.abad.duobtms.database.model.application.ApplicationRoadAndDriver;
import tj.abad.duobtms.database.model.application.ApplicationType;
import tj.abad.duobtms.database.projection.ApplicationRoadAndDriverProjection;
import tj.abad.duobtms.database.projection.TotalTransactionProjection;

import java.time.LocalDateTime;

public interface ApplicationRoadAndDriverRepository extends ApplicationBasedRepository<ApplicationRoadAndDriver> {
    ApplicationRoadAndDriver getTopByRoadAndTypeOrderByIdDesc(Road road, ApplicationType type);

    @Query("SELECT distinct a FROM ApplicationRoadAndDriver a")
    Page<ApplicationRoadAndDriverProjection> getAllApplication(Pageable pageable);

    Page<ApplicationRoadAndDriverProjection> findAllByUpdatedDateBetween(LocalDateTime from, LocalDateTime to, Pageable pageable);

    @Query("SELECT a FROM ApplicationRoadAndDriver a WHERE a.id = :id")
    ApplicationRoadAndDriverProjection getApplicationById(Long id);

    @Query("select sum( case when ard.type='INCOME' then ard.actualAmount else 0 end ) as actualAmountIncome, " +
            "sum( case when ard.type='INCOME' then ard.convertAmount else 0 end ) as convertAmountIncome," +
            "sum( case when ard.type='OUTCOME' then ard.actualAmount else 0 end ) as actualAmountOutcome," +
            "sum( case when ard.type='OUTCOME' then ard.convertAmount else 0 end ) as convertAmountOutcome, " +
            "ard.convertMoneyUnit as convertMoneyUnit from ApplicationRoadAndDriver ard " +
            "where ard.status='PAID' and ard.inWarehouse.id= :inWarehouse and (ard.updatedDate >= :from and ard.updatedDate <= :to)" +
            "group by ard.inWarehouse, ard.convertMoneyUnit")
    TotalTransactionProjection getTotalBalance(LocalDateTime from, LocalDateTime to, Long inWarehouse);
}
