package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.CargoType;
import tj.abad.duobtms.sync.projection.CargoTypeProjection;

import java.time.LocalDateTime;
import java.util.List;

public interface CargoTypeRepository extends JpaRepository<CargoType, Long>, JpaSpecificationExecutor<CargoType> {
    List<CargoTypeProjection> findAllByUpdatedDateAfter(LocalDateTime updated);

    CargoType getByDefaultValueIsTrue();
}
