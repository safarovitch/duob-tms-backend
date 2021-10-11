package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.Truck;
import tj.abad.duobtms.database.projection.TruckProjection;

import java.util.List;

public interface TruckRepository extends JpaRepository<Truck, Long>, JpaSpecificationExecutor<Truck> {
    @Query("select t from Truck t")
    List<TruckProjection> getAll();

    @Query("select sum(t.residueOfTank) from Truck t")
    double sumResidueOfTank();
}
