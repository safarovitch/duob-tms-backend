package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.Tariff;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.database.projection.TariffOptionProjection;
import tj.abad.duobtms.sync.projection.TariffProjection;

import javax.persistence.Tuple;
import java.time.LocalDateTime;
import java.util.List;

public interface TariffRepository extends JpaRepository<Tariff, Long>, JpaSpecificationExecutor<Tariff> {

    @Query(value = "select t.*, t.updated_date as updatedDate from tariffs t " +
            "where t.parent_id is null and t.updated_date >= :updated order by t.updated_date", nativeQuery = true)
    List<TariffProjection> findAllByUpdatedDateAfter(LocalDateTime updated);

    Tariff getByDefaultValueIsTrueAndWarehouseIs(Warehouse warehouse);

    Tariff getByParent(Tariff parent);

    boolean existsByName(String name);

    @Query(value = "select t.warehouse_id as warehouseId from tariffs t where t.deleted = false and t.id = :id", nativeQuery = true)
    Tuple getByIdWithWarehouseId(Long id);

    @Query(value = "select t.createdDate as createdDate from Tariff t where t.parent = :tariff")
    Object fetchPrevDateByParentId(Tariff tariff);

    <T> List<T> findAllBy(Class<T> tClass);

    @Query(value = "select  t.id as id, concat(t.name, to_char(t.created_date,'yyymmdd')) as name from tariffs t " +
            "where t.warehouse_id = :warehouseId and t.deleted = false", nativeQuery = true)
    List<TariffOptionProjection> findAllByWarehouseId(Long warehouseId);


}
