package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.Fuel;
import tj.abad.duobtms.database.model.RefuelingType;

import java.util.List;

public interface FuelRepository extends JpaRepository<Fuel, Long>, JpaSpecificationExecutor<Fuel> {

    List<Fuel> getAllByRoadIdAndType(Long roadId, RefuelingType type);

}
