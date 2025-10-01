package tj.abad.duobtms.database.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.history.RevisionRepository;
import tj.abad.duobtms.database.model.CargoStatus;
import tj.abad.duobtms.database.model.IncomeCargo;
import tj.abad.duobtms.database.projection.CargoVolumeProjection;
import tj.abad.duobtms.response.ClientCargosProjection;
import tj.abad.duobtms.response.RoadIncomeCargosProjection;
import tj.abad.duobtms.sync.projection.IncomeCargoSyncProjection;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface IncomeCargoRepository extends RevisionRepository<IncomeCargo, Long, Integer>,
        CustomIncomeCargoRepository, JpaRepository<IncomeCargo, Long>, JpaSpecificationExecutor<IncomeCargo> {

    List<IncomeCargo> findAllByTariffId(Long tariffId);

    boolean existsByTariffId(Long tariffId);

    List<IncomeCargo> findAllByTariffIdAndCreatedDateGreaterThanEqual(Long tariffId, LocalDateTime from);

    @Query(nativeQuery = true, value = "select count(ic.id) as qty from income_cargos ic where ic.sync_date >= :lastPoint")
    Long countBySyncDateIsGreaterThan(Long lastPoint);

    @Query(nativeQuery = true, value = "select ic.* from income_cargos ic where ic.sync_date >= :lastPoint")
    Page<IncomeCargoSyncProjection> findAllBySyncDateIsGreaterThan(Long lastPoint, Pageable pageable);

    @Query(nativeQuery = true, value = "select ic.* from income_cargos ic where ic.archived = false and ic.sync_date >= :lastPoint")
    Page<IncomeCargoSyncProjection> findAllByFirstTime(Long lastPoint, Pageable pageable);

    Optional<IncomeCargo> findBySyncId(String syncId);

    @Query("SELECT distinct ic FROM IncomeCargo ic LEFT JOIN  ic.cargos c " +
            "where ic.client.id = :clientId and (ic.createdDate >= :from and ic.createdDate <=:to) and c.status in (:cargoStatuses)")
    Page<ClientCargosProjection> findAllByClientIdAndCargoStatus(Long clientId, LocalDateTime from,
                                                                 LocalDateTime to, List<CargoStatus> cargoStatuses, Pageable pageable);

    @Query("SELECT distinct ic FROM IncomeCargo ic LEFT JOIN  ic.cargos c " +
            "where ic.client.id = :clientId and c.barcode Like %:barcode% and (ic.createdDate >= :from and ic.createdDate <=:to) and c.status in (:cargoStatuses)")
    Page<ClientCargosProjection> findAllByClientIdAndCargoStatusAndBarcode(Long clientId, String barcode, LocalDateTime from,
                                                                           LocalDateTime to, List<CargoStatus> cargoStatuses, Pageable pageable);

    @Query("SELECT distinct ic  FROM IncomeCargo ic LEFT JOIN  ic.cargos c  where c.road.id = :roadId")
    Page<RoadIncomeCargosProjection> findAllByRoadId(Long roadId, Pageable pageable);

    @Query("SELECT distinct ic  FROM IncomeCargo ic LEFT JOIN  ic.cargos c  where c.road.id = :roadId and ic.client.code LIKE %:clientCode%")
    Page<RoadIncomeCargosProjection> findAllByRoadIdAndClientCode(Long roadId, String clientCode, Pageable pageable);

    @Query("SELECT distinct ic  FROM IncomeCargo ic LEFT JOIN  ic.cargos c  where c.road.id = :roadId and c.barcode LIKE %:barcode%")
    Page<RoadIncomeCargosProjection> findAllByRoadIdAndBarcode(Long roadId, String barcode, Pageable pageable);

    @Query("SELECT distinct ic  FROM IncomeCargo ic LEFT JOIN  ic.cargos c  where c.road.id = :roadId and ic.client.code LIKE %:clientCode% and c.barcode LIKE %:barcode%")
    Page<RoadIncomeCargosProjection> findAllByRoadIdAndClientCodeAndBarcode(Long roadId, String clientCode, String barcode, Pageable pageable);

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

    @Query(value = "select date(ic.created_date) as createdDate\n" +
            "     , t.name                as tariff\n" +
            "     , t.top_mass_in_cube    as typeCalc\n" +
            "     , p.code                as store\n" +
            "     , ct.name               as cargoType\n" +
            "     , ic.weight_cargo       as weightOne\n" +
            "     , ic.width_cargo        as width\n" +
            "     , ic.length_cargo       as length\n" +
            "     , ic.height_cargo       as height\n" +
            "     , sum(ic.qty_in_group)     quantity\n" +
            "     , sum(ic.total_volume)     volume\n" +
            "     , sum(ic.total_weight)     weight\n" +
            "     , sum(ic.amount)           amount\n" +
            "from income_cargos ic\n" +
            "         left join tariffs t on t.id = ic.tariff_id\n" +
            "         left join providers p on p.id = ic.provider_id\n" +
            "         left join cargos_types ct on ct.id = ic.cargo_type_id\n" +
            "where ic.deleted = false\n" +
            "  and ic.client_id = :clientId\n" +
            "  and date(ic.created_date) between :from and :to\n" +
            "group by date(ic.created_date), t.name, t.top_mass_in_cube, p.code, ct.name, ic.width_cargo, ic.length_cargo, ic.height_cargo,\n" +
            "         ic.weight_cargo\n" +
            "order by date(ic.created_date)", nativeQuery = true)
    List<CargoVolumeProjection> getAllByClientId(Long clientId, LocalDate from, LocalDate to);
}
