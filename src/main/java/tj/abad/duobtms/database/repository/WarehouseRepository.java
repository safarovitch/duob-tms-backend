package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tj.abad.duobtms.database.model.Warehouse;

public interface WarehouseRepository extends JpaRepository<Warehouse, Long> {
}
