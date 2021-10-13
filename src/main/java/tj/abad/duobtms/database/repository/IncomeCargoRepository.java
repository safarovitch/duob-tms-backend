package tj.abad.duobtms.database.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.Client;
import tj.abad.duobtms.database.model.IncomeCargo;
import tj.abad.duobtms.response.ClientCargosProjection;
import tj.abad.duobtms.sync.projection.IncomeCargoProjection;

import java.util.List;

public interface IncomeCargoRepository extends JpaRepository<IncomeCargo, String>, JpaSpecificationExecutor<IncomeCargo> {
    List<IncomeCargoProjection> findAllByWarehouseIdAndSyncDateIsGreaterThan(Long warehouseId, Long lastPoint);

    Page<ClientCargosProjection> findAllByClient(Client client, Pageable pageable);

    /*@Query(value = "update income_cargos ic set ic.sync_date =:value where ic.id =:id", nativeQuery = true)
    @Modifying
    void updateSyncDate(Long value, Long id);*/
}
