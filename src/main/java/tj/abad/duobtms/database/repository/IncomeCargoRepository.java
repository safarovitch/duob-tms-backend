package tj.abad.duobtms.database.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.history.RevisionRepository;
import tj.abad.duobtms.database.model.CargoStatus;
import tj.abad.duobtms.database.model.IncomeCargo;
import tj.abad.duobtms.response.ClientCargosProjection;
import tj.abad.duobtms.response.RoadIncomeCargosProjection;
import tj.abad.duobtms.sync.projection.IncomeCargoProjection;
import tj.abad.duobtms.sync.projection.IncomeCargoSyncProjection;

import java.util.List;
import java.util.Optional;

public interface IncomeCargoRepository extends RevisionRepository<IncomeCargo, Long, Integer>,
        JpaRepository<IncomeCargo, Long>, JpaSpecificationExecutor<IncomeCargo> {

    @Query(nativeQuery = true, value = "select ic.* from income_cargos ic where ic.sync_date >= :lastPoint")
    List<IncomeCargoSyncProjection> findAllBySyncDateIsGreaterThan(Long lastPoint);

    Optional<IncomeCargo> findBySyncId(String syncId);

    @Query("SELECT distinct ic FROM IncomeCargo ic LEFT JOIN  ic.cargos c where ic.client.id = :clientId and c.status in (:cargoStatuses)")
    Page<ClientCargosProjection> findAllByClientIdAndCargoStatus(Long clientId, List<CargoStatus> cargoStatuses, Pageable pageable);

    @Query("SELECT distinct ic  FROM IncomeCargo ic LEFT JOIN  ic.cargos c  where c.road.id = :roadId")
    Page<RoadIncomeCargosProjection> findAllByRoadId(Long roadId, Pageable pageable);
}
