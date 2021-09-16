package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.IncomeCargo;
import tj.abad.duobtms.sync.projection.IncomeCargoProjection;

import java.util.List;

public interface IncomeCargoRepository extends JpaRepository<IncomeCargo, String>, JpaSpecificationExecutor<IncomeCargo> {
    List<IncomeCargoProjection> findAllBySyncDateIsGreaterThan(Long lastPoint);
}
