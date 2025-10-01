package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.Truck;
import tj.abad.duobtms.database.projection.TruckProjection;
import tj.abad.duobtms.response.TruckForRoadResponse;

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

    @Query("SELECT distinct new tj.abad.duobtms.response.TruckForRoadResponse(t.id,t.number,dr.name,tr.number, t.weight) FROM Truck t  LEFT JOIN t.trailer tr JOIN t.driver dr WHERE t.id NOT IN (SELECT t1.id FROM Truck t1 JOIN t.roads r WHERE r.status in('ACTIVE', 'LOADED'))")
    List<TruckForRoadResponse> getAllByDriverNotNullAndRoadsStatusIsFalse();
}
