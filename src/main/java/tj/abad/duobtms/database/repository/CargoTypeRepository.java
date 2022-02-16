package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.CargoType;
import tj.abad.duobtms.database.model.Product;
import tj.abad.duobtms.sync.projection.CargoTypeProjection;

import java.time.LocalDateTime;
import java.util.List;

public interface CargoTypeRepository extends JpaRepository<CargoType, Long>, JpaSpecificationExecutor<CargoType> {
    @Query(nativeQuery = true, value = "select ct.*, ct.updated_date as updatedDate from cargos_types ct where ct.updated_date>= :updated")
    List<CargoTypeProjection> findAllByUpdatedDateAfter(LocalDateTime updated);

    <T> List<T> findAllProjectedBy(Class<T> projection);

    CargoType getByDefaultValueIsTrue();

    CargoType findFirstByName(String name);
}
