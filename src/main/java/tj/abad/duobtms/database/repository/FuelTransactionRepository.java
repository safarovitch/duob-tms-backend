package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.FuelTransaction;

public interface FuelTransactionRepository extends JpaRepository<FuelTransaction, Long>, JpaSpecificationExecutor<FuelTransaction> {
}
