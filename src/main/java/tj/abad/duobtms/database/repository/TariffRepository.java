package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.Tariff;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.sync.projection.TariffProjection;

import java.time.LocalDateTime;
import java.util.List;

public interface TariffRepository extends JpaRepository<Tariff, Long>, JpaSpecificationExecutor<Tariff> {
    List<TariffProjection> findAllByUpdatedDateAfter(LocalDateTime updated);

    Tariff getByDefaultValueIsTrueAndWarehouseIs(Warehouse warehouse);
}
