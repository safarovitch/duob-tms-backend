package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.CargoStorage;
import tj.abad.duobtms.sync.projection.CargoStorageProjection;
import tj.abad.duobtms.sync.projection.ProductProjection;

import java.time.LocalDateTime;
import java.util.List;

public interface CargoStorageRepository extends JpaRepository<CargoStorage, Long> {

    @Query(nativeQuery = true, value = "select cs.*, cs.updated_date as updatedDate from cargo_storages cs where cs.updated_date >= :updated order by cs.updated_date")
    List<CargoStorageProjection> findAllByUpdatedDateAfter(LocalDateTime updated);
}