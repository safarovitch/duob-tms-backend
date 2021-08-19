package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.CargoType;

public interface CargoTypeRepository extends JpaRepository<CargoType, Long>, JpaSpecificationExecutor<CargoType> {
}
