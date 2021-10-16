package tj.abad.duobtms.database.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.CargoStatus;
import tj.abad.duobtms.database.model.Client;
import tj.abad.duobtms.database.model.IncomeCargo;
import tj.abad.duobtms.response.ClientCargosProjection;
import tj.abad.duobtms.response.RoadIncomeCargosProjection;
import tj.abad.duobtms.sync.projection.IncomeCargoProjection;

import java.util.List;

public interface IncomeCargoRepository extends JpaRepository<IncomeCargo, String>, JpaSpecificationExecutor<IncomeCargo> {
    List<IncomeCargoProjection> findAllByWarehouseIdAndSyncDateIsGreaterThan(Long warehouseId, Long lastPoint);

    @Query("SELECT distinct ic FROM IncomeCargo ic LEFT JOIN  ic.cargos c where ic.client.id = :clientId and c.status = :cargoStatus")
    Page<ClientCargosProjection> findAllByClientIdAndCargoStatus(Long clientId, CargoStatus cargoStatus, Pageable pageable);

    @Query("SELECT distinct ic FROM IncomeCargo ic LEFT JOIN  ic.cargos c where ic.client.id = :clientId and c.status <> :cargoStatus")
    Page<ClientCargosProjection> findAllByClientIdAndNotCargoStatus(Long clientId, CargoStatus cargoStatus, Pageable pageable);

    @Query("SELECT distinct ic  FROM IncomeCargo ic LEFT JOIN  ic.cargos c  where c.road.id = :roadId")
    Page<RoadIncomeCargosProjection> findAllByRoadId(Long roadId, Pageable pageable);
}
