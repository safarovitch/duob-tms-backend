package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.Cargo;
import tj.abad.duobtms.sync.projection.CargoProjection;

import java.util.List;

public interface CargoRepository extends JpaRepository<Cargo, String>, JpaSpecificationExecutor<Cargo> {
    List<CargoProjection> findAllBySyncDateIsGreaterThan(Long lastPoint);
}