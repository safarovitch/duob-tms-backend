package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.Warehouse;

import java.time.LocalDateTime;
import java.util.List;

public interface WarehouseRepository extends JpaRepository<Warehouse, Long>, JpaSpecificationExecutor<Warehouse> {
    List<Warehouse> findAllByUpdatedDateAfter(LocalDateTime updated);
}
