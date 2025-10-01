package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.TruckType;
import tj.abad.duobtms.database.projection.TruckTypeProjection;

import java.util.List;

public interface TruckTypeRepository extends JpaRepository<TruckType, Long> {

    @Query("SELECT t from TruckType t")
    List<TruckTypeProjection> getAll();
}
