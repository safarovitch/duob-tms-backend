package tj.abad.duobtms.database.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import tj.abad.duobtms.database.model.ClientCredit;
import tj.abad.duobtms.database.projection.ClientCreditHistoryProjection;
import tj.abad.duobtms.database.projection.ClientCreditProjection;

import java.util.List;

public interface ClientCreditRepository extends JpaRepository<ClientCredit, Long> {
    ClientCreditProjection getOneById(Long id);

    //    @Query("SELECT cc FROM ClientCredit cc WHERE cc.client.id = :clientId")

    Page<ClientCreditProjection> findAllByClientId(Long clientId, Pageable pageable);

    //    @Query("SELECT cc FROM ClientCredit cc WHERE cc.parent.id = :parentId")
    List<ClientCreditHistoryProjection> findAllByParentId(Long parentId);
}
