package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tj.abad.duobtms.database.model.Client;
import tj.abad.duobtms.sync.projection.ClientProjection;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long>, JpaSpecificationExecutor<Client> {
    List<ClientProjection> findAllByUpdatedDateAfter(LocalDateTime updated);

    <T> List<T> findBy(Class<T> projection);

    @Query("SELECT count(cg) FROM Client c JOIN c.clientIncomeCargos cic JOIN cic.cargos cg WHERE c.id = :clientId AND cg.status = false")
    double findPlaceNumber(Long clientId);

    @Query("select c.balance from Client c where c.id = :id")
    BigDecimal getBalanceById(@Param("id") Long id);
}
