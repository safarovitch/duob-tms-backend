package tj.abad.duobtms.database.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.history.RevisionRepository;
import tj.abad.duobtms.database.model.CargoStatus;
import tj.abad.duobtms.database.model.IncomeCargo;
import tj.abad.duobtms.database.projection.WarehouseStateProjection;
import tj.abad.duobtms.response.ClientCargosProjection;
import tj.abad.duobtms.response.RoadIncomeCargosProjection;
import tj.abad.duobtms.sync.projection.IncomeCargoSyncProjection;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface IncomeCargoRepository extends RevisionRepository<IncomeCargo, Long, Integer>,
        JpaRepository<IncomeCargo, Long>, JpaSpecificationExecutor<IncomeCargo> {

    @Query(nativeQuery = true, value = "select ic.* from income_cargos ic where ic.sync_date >= :lastPoint")
    List<IncomeCargoSyncProjection> findAllBySyncDateIsGreaterThan(Long lastPoint);

    Optional<IncomeCargo> findBySyncId(String syncId);

    @Query("SELECT distinct ic FROM IncomeCargo ic LEFT JOIN  ic.cargos c " +
            "where ic.client.id = :clientId and (ic.createdDate >= :from and ic.createdDate <=:to) and c.status in (:cargoStatuses)")
    Page<ClientCargosProjection> findAllByClientIdAndCargoStatus(Long clientId, LocalDateTime from,
                                                                 LocalDateTime to, List<CargoStatus> cargoStatuses, Pageable pageable);

    @Query("SELECT distinct ic FROM IncomeCargo ic LEFT JOIN  ic.cargos c " +
            "where ic.client.id = :clientId and c.barcode Like %:barcode% and (ic.createdDate >= :from and ic.createdDate <=:to) and c.status in (:cargoStatuses)")
    Page<ClientCargosProjection> findAllByClientIdAndCargoStatusAndBarcode(Long clientId,String barcode, LocalDateTime from,
                                                                 LocalDateTime to, List<CargoStatus> cargoStatuses, Pageable pageable);


    @Query("SELECT distinct ic  FROM IncomeCargo ic LEFT JOIN  ic.cargos c  where c.road.id = :roadId")
    Page<RoadIncomeCargosProjection> findAllByRoadId(Long roadId, Pageable pageable);

    @Query("SELECT distinct ic  FROM IncomeCargo ic LEFT JOIN  ic.cargos c  where c.road.id = :roadId and ic.client.code LIKE %:clientCode%")
    Page<RoadIncomeCargosProjection> findAllByRoadIdAndClientCode(Long roadId, String clientCode, Pageable pageable);

    @Query("SELECT distinct ic  FROM IncomeCargo ic LEFT JOIN  ic.cargos c  where c.road.id = :roadId and c.barcode LIKE %:barcode%")
    Page<RoadIncomeCargosProjection> findAllByRoadIdAndBarcode(Long roadId, String barcode, Pageable pageable);

    @Query("SELECT distinct ic  FROM IncomeCargo ic LEFT JOIN  ic.cargos c  where c.road.id = :roadId and ic.client.code LIKE %:clientCode%a and c.barcode LIKE %:barcode%")
    Page<RoadIncomeCargosProjection> findAllByRoadIdAndClientCodeAndBarcode(Long roadId, String clientCode, String barcode, Pageable pageable);


    @Query(value = "select sum(t1.total_weight) as weight, sum(t1.total_volume) as volume, sum(t1.amount) as price, sum(place) as place\n" +
            " from (select distinct ic.*, count(distinct c.barcode) as place\n" +
            "       from income_cargos ic\n" +
            "                join cargos c on (ic.id = c.income_cargo_id)\n" +
            "       where ic.deleted = 'false'\n" +
            "         and c.status = :status group by ic.id) as t1", nativeQuery = true)
    WarehouseStateProjection getTotalByStatusForAllWarehouses(String status);

    @Query(value = "select sum(t1.total_weight) as weight, sum(t1.total_volume) as volume, sum(t1.amount) as price, sum(place) as place\n" +
            " from (select distinct ic.*, count(distinct c.barcode) as place\n" +
            "       from income_cargos ic\n" +
            "                join cargos c on (ic.id = c.income_cargo_id)\n" +
            "       where ic.deleted = 'false'\n" +
            "         and c.status = :status and c.warehouse_id = :warehouseId group by ic.id) as t1", nativeQuery = true)
    WarehouseStateProjection getTotalByStatusAndWarehouse(String status, Long warehouseId);

    @Query(nativeQuery = true, value = "select sum(t1.total_weight) from (select distinct ic.* from income_cargos ic join cargos c on ic.id = c.income_cargo_id where c.road_id = ?) as t1")
    Double getTotalWeightFromRoad(Long roadId);

    @Query(nativeQuery = true, value = "select sum(t1.total_volume) from (select distinct ic.* from income_cargos ic join cargos c on ic.id = c.income_cargo_id where c.road_id = ?) as t1")
    Double getTotalVolumeFromRoad(Long roadId);

    @Query(nativeQuery = true, value = "select sum(t1.amount) from (select distinct ic.* from income_cargos ic join cargos c on ic.id = c.income_cargo_id where c.road_id = ?) as t1")
    Double getTotalAmountFromRoad(Long roadId);

    @Query(nativeQuery = true, value = "select sum(t1.qty_in_group) from (select distinct ic.* from income_cargos ic join cargos c on ic.id = c.income_cargo_id where c.road_id = ?) as t1")
    Double getTotalPlaceFromRoad(Long roadId);

    @Query(value = "select ic from IncomeCargo ic join ic.cargos c where c.barcode = :barcode")
    IncomeCargo getByCargoBarcode(String barcode);

    @Query(value = "select ic from IncomeCargo ic where ic.id = :incomeCargoId")
    IncomeCargo getByIncomeCargoId(Long incomeCargoId);
}
