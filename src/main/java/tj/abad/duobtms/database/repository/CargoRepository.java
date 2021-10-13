package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.Cargo;
import tj.abad.duobtms.dto.CargoDto;
import tj.abad.duobtms.sync.projection.CargoProjection;

import javax.crypto.spec.OAEPParameterSpec;
import java.util.List;
import java.util.Optional;

public interface CargoRepository extends JpaRepository<Cargo, Long>, JpaSpecificationExecutor<Cargo> {
    List<CargoProjection> findAllByWarehouseIdAndSyncDateIsGreaterThan(Long warehouseId, Long lastPoint);

    Optional<Cargo> findBySyncId(String syncId);
}