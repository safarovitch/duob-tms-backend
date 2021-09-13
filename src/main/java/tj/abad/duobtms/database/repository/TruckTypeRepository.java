package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tj.abad.duobtms.database.model.TruckType;

public interface TruckTypeRepository extends JpaRepository<TruckType, Long> {
}
