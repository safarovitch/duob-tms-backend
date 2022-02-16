package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.Product;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.sync.projection.WarehouseProjection;

import java.time.LocalDateTime;
import java.util.List;

public interface WarehouseRepository extends JpaRepository<Warehouse, Long>, JpaSpecificationExecutor<Warehouse> {
    @Query(nativeQuery = true, value = "select w.*, w.updated_date as updatedDate from warehouses w where w.updated_date>= :updated")
    List<WarehouseProjection> findAllByUpdatedDateAfter(LocalDateTime updated);

    @Query(value = "select * from warehouses w left join employees e on (w.id=e.warehouse_id) where e.id=:employeeId", nativeQuery = true)
    Warehouse findByEmployee(Long employeeId);

    Warehouse findFirstByName(String name);
}
