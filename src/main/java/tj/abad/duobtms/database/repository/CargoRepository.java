package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.Cargo;
import tj.abad.duobtms.sync.projection.CargoSyncProjection;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface CargoRepository extends JpaRepository<Cargo, Long>, JpaSpecificationExecutor<Cargo> {

    @Query(nativeQuery = true, value = "select t.*, ic.sync_id as incomeCargoUUID from cargos t inner join income_cargos ic on ic.id = t.income_cargo_id where t.sync_date >= :lastPoint")
    List<CargoSyncProjection> findAllBySyncDateIsGreaterThan(Long lastPoint);

    Optional<Cargo> findBySyncId(String syncId);

    @Query(nativeQuery = true, value = "select c.* from cargos c  where c.income_cargo_id = :incomeCargoId")
    Collection<Cargo> findByIncomeCargoId(Long incomeCargoId);

}