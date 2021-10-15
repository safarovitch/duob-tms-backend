package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tj.abad.duobtms.database.model.CargoStatus;
import tj.abad.duobtms.database.model.Client;
import tj.abad.duobtms.sync.projection.ClientProjection;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long>, JpaSpecificationExecutor<Client> {
    List<ClientProjection> findAllByUpdatedDateAfter(LocalDateTime updated);

    <T> List<T> findBy(Class<T> projection);

    @Query("SELECT count(cg) FROM Client c JOIN c.clientIncomeCargos cic JOIN cic.cargos cg WHERE c.id = :clientId AND cg.status <> :cargoStatus")
    double findPlaceNumber(Long clientId, CargoStatus cargoStatus);

    @Query(nativeQuery = true, value = "select sum(t1.am) as amount from (select ic.client_id as cl_id, ic.amount as am from income_cargos ic where ic.client_id = :clientId and ic.id not in (select distinct c2.income_cargo_id from cargos c2 where c2.status = :cargoStatus)) t1 group by t1.cl_id;")
    Optional<BigDecimal> amountOfCargos(Long clientId, String cargoStatus);

    @Query("select c.balance from Client c where c.id = :id")
    BigDecimal getBalanceById(@Param("id") Long id);
}
