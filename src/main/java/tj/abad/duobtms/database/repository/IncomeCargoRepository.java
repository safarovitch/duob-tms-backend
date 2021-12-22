package tj.abad.duobtms.database.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.CargoStatus;
import tj.abad.duobtms.database.model.IncomeCargo;
import tj.abad.duobtms.database.projection.WarehouseStateProjection;
import tj.abad.duobtms.response.ClientCargosProjection;
import tj.abad.duobtms.response.RoadIncomeCargosProjection;
import tj.abad.duobtms.sync.projection.IncomeCargoProjection;

import java.util.List;

public interface IncomeCargoRepository extends JpaRepository<IncomeCargo, String>, JpaSpecificationExecutor<IncomeCargo> {
    List<IncomeCargoProjection> findAllBySyncDateIsGreaterThan(Long lastPoint);

    @Query("SELECT distinct ic FROM IncomeCargo ic LEFT JOIN  ic.cargos c where ic.client.id = :clientId and c.status in (:cargoStatuses)")
    Page<ClientCargosProjection> findAllByClientIdAndCargoStatus(Long clientId, List<CargoStatus> cargoStatuses, Pageable pageable);

    @Query("SELECT distinct ic  FROM IncomeCargo ic LEFT JOIN  ic.cargos c  where c.road.id = :roadId")
    Page<RoadIncomeCargosProjection> findAllByRoadId(Long roadId, Pageable pageable);

    @Query(value = "select round(sum(total_volume), 3) as volume, round(sum(total_price), 3) as price, round(sum(total_place), 3) as place from (select distinct ic.total_volume total_volume,\n" +
            "       ic.amount total_price,\n" +
            "       ic.qty_in_group total_place\n" +
            "from income_cargos ic\n" +
            "         join cargos c on (ic.id = c.income_cargo_id)\n" +
            "where ic.deleted = 'false' and c.status = :status) as t1", nativeQuery = true)
    WarehouseStateProjection getTotalByStatusForAllWarehouses(String status);

    @Query(value = "select round(sum(total_volume), 3) as volume, round(sum(total_price), 3) as price, round(sum(total_place), 3) as place from (select distinct ic.total_volume total_volume,\n" +
            "       ic.amount total_price,\n" +
            "       ic.qty_in_group total_place\n" +
            "from income_cargos ic\n" +
            "         join cargos c on (ic.id = c.income_cargo_id)\n" +
            "where ic.deleted = 'false' and c.status = ? and c.warehouse_id = ?) as t1", nativeQuery = true)
    WarehouseStateProjection getTotalByStatusAndWarehouse(String status, Long warehouseId);

}
