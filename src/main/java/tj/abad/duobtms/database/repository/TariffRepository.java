package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.Tariff;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.sync.projection.TariffProjection;

import java.time.LocalDateTime;
import java.util.List;

public interface TariffRepository extends JpaRepository<Tariff, Long>, JpaSpecificationExecutor<Tariff> {

    @Query(nativeQuery = true, value = "select t.*, t.updated_date as updatedDate from tariffs t where t.updated_date>= :updated and t.parent_id is null")
    List<TariffProjection> findAllByUpdatedDateAfter(LocalDateTime updated);

    Tariff getByDefaultValueIsTrueAndWarehouseIs(Warehouse warehouse);
    Tariff getByParent(Tariff parent);
    Tariff getByName(String name);

    <T> List<T> findAllByParentIsNull(Class<T> tClass);
}
