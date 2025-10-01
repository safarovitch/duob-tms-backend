package tj.abad.duobtms.database.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.Cargo;
import tj.abad.duobtms.database.projection.ClientPhoneProjection;
import tj.abad.duobtms.sync.projection.CargoSyncProjection;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface CargoRepository extends JpaRepository<Cargo, Long>, JpaSpecificationExecutor<Cargo> {

    @Query(nativeQuery = true, value = "select * from cargos c where c.id = :cargoId")
    Cargo getByIdNative(Long cargoId);

    @Query(nativeQuery = true, value = "select count(c.id) as qty from cargos c where c.sync_date >= :lastPoint")
    Long countBySyncDateIsGreaterThan(Long lastPoint);

    @Query(nativeQuery = true, value = "select t.*, ic.sync_id as incomeCargoUUID, aci.sync_id as applicationId " +
            "from cargos t inner join income_cargos ic on ic.id = t.income_cargo_id " +
            "left join application_cargo_issues aci on t.application_id = aci.id where t.sync_date >= :lastPoint")
    Page<CargoSyncProjection> findAllBySyncDateIsGreaterThan(Long lastPoint, Pageable pageable);

    @Query(nativeQuery = true, value = "select t.*, ic.sync_id as incomeCargoUUID, aci.sync_id as applicationId " +
            "from cargos t inner join income_cargos ic on ic.id = t.income_cargo_id " +
            "left join application_cargo_issues aci on t.application_id = aci.id where t.archived = false and t.sync_date >= :lastPoint")
    Page<CargoSyncProjection> findAllByFirstTime(Long lastPoint, Pageable pageable);

    Optional<Cargo> findBySyncId(String syncId);

    @Query(nativeQuery = true, value = "select c.* from cargos c  where c.income_cargo_id = :incomeCargoId")
    Collection<Cargo> findByIncomeCargoId(Long incomeCargoId);

    @Query(nativeQuery = true, value = "select  cl.id, u.code, u.name, cl.phone_number as phoneNumber, count(cl.id) as cargoQty\n" +
            "from cargos c\n" +
            "         inner join income_cargos ic on ic.id = c.income_cargo_id\n" +
            "         inner join clients cl on cl.id = ic.client_id\n" +
            "         inner join users u on cl.id = u.id\n" +
            "where c.status = 'ARRIVED'\n" +
            " and (c.arrival_date >= :from and c.arrival_date <= :to ) \n" +
            "group by cl.id, u.code, u.name")
    List<ClientPhoneProjection> findAllByArrivalDateBetween(LocalDateTime from, LocalDateTime to);

    @Query(nativeQuery = true, value = "select cl.id, u.code, u.name, cl.phone_number as phoneNumber, count(cl.id) as cargoQty\n" +
            "from cargos c\n" +
            "         inner join income_cargos ic on ic.id = c.income_cargo_id\n" +
            "         inner join clients cl on cl.id = ic.client_id\n" +
            "         inner join users u on cl.id = u.id\n" +
            "         inner join cargo_storages cs on c.cargo_storage_id = cs.id\n" +
            "where c.status = 'ARRIVED'\n" +
            "  and (c.arrival_date + interval '1 day' * (cs.free_time-1) >= :from and c.arrival_date + interval '1 day'* (cs.free_time-1)<= :to )\n" +
            "group by cl.id, u.code, u.name")
    List<ClientPhoneProjection> findAllByExpiredDate(LocalDateTime from, LocalDateTime to);
}