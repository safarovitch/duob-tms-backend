package tj.abad.duobtms.database.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.ClientCredit;
import tj.abad.duobtms.database.projection.ClientCreditHistoryProjection;
import tj.abad.duobtms.database.projection.ClientCreditProjection;

import java.util.List;

public interface ClientCreditRepository extends JpaRepository<ClientCredit, Long> {
    ClientCreditProjection getOneById(Long id);

    Page<ClientCreditProjection> findAllByClientId(Long clientId, Pageable pageable);
    Page<ClientCreditProjection> findAllByClientIdAndWarehouseId(Long clientId, Long warehouseId, Pageable pageable);

    List<ClientCreditHistoryProjection> findAllByParentId(Long parentId);

    @Query("SELECT count(cc) FROM ClientCredit cc WHERE cc.client.id = :clientId AND cc.adminApproval = false")
    Long findAllAdminUnconfirmedCredits(Long clientId);

    @Query("SELECT count(cc) FROM ClientCredit cc WHERE cc.client.id = :clientId AND cc.adminApproval = true AND cc.cashierApproval = false")
    Long findAllCashierUnconfirmedCredits(Long clientId);

    @Query("SELECT count(cc) FROM ClientCredit cc WHERE cc.client.id = :clientId AND cc.adminApproval = true AND cc.cashierApproval = false AND cc.warehouse.id = :warehouseId")
    Long findAllCashierUnconfirmedCreditsByClientIdAndWarehouseId(Long clientId, Long warehouseId);
}
