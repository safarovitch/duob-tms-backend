package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.Truck;
import tj.abad.duobtms.database.projection.TruckProjection;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface TruckRepository extends JpaRepository<Truck, Long>, JpaSpecificationExecutor<Truck> {

    Truck findByDriverId(Long driverId);
    Truck findByTrailerId(Long trailerId);

    @Query("select t from Truck t")
    List<TruckProjection> getAll();

    @Query("select sum(t.residueOfTank) from Truck t")
    Optional<BigDecimal> sumResidueOfTank();
}
