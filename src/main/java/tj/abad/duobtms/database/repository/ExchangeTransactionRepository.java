package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.ExchangeTransaction;

public interface ExchangeTransactionRepository extends JpaRepository<ExchangeTransaction, Long>, JpaSpecificationExecutor<ExchangeTransaction> {
}
