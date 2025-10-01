package tj.abad.duobtms.database.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tj.abad.duobtms.database.model.CargoStatus;
import tj.abad.duobtms.database.model.Client;
import tj.abad.duobtms.database.projection.ClientReconciliationProjection;
import tj.abad.duobtms.sync.projection.ClientProjection;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface ClientRepository extends JpaRepository<Client, Long>, JpaSpecificationExecutor<Client> {

    @Query(value = "select u.*, c.address, c.balance, c.birthdate,c.phone_number as phoneNumber, " +
            "u.updated_date as updatedDate from clients c inner join users u on c.id = u.id " +
            "where u.updated_date >= :updated order by u.updated_date", nativeQuery = true)
    List<ClientProjection> findAllByUpdatedDateAfter(LocalDateTime updated);

    <T> List<T> findBy(Class<T> projection);

    @Query("SELECT count(cg) FROM Client c JOIN c.clientIncomeCargos cic JOIN cic.cargos cg WHERE c.id = :clientId AND cg.status NOT IN (:cargoStatuses)")
    double findPlaceNumber(Long clientId, List<CargoStatus> cargoStatuses);

    @Query(nativeQuery = true, value = "select sum(t1.am) as amount from (select ic.client_id as cl_id, ic.amount as am from income_cargos ic where ic.client_id = :clientId and ic.id not in (select distinct c2.income_cargo_id from cargos c2 where c2.status in (:cargoStatuses))) t1 group by t1.cl_id;")
    Optional<BigDecimal> amountOfCargos(Long clientId, List<String> cargoStatuses);

    @Query("select c.balance from Client c where c.id = :id")
    BigDecimal getBalanceById(@Param("id") Long id);

    @Query(value = "SELECT a.date,\n" +
            "       sum(a.income)           income,\n" +
            "       sum(a.incomeQuantity)  incomeQuantity,\n" +
            "       sum(a.outcome)          outcome,\n" +
            "       sum(a.outcomeQuantity) outcomeQuantity,\n" +
            "       sum(a.discount) as discount,\n" +
            "       sum(a.discountQuantity) as discountQuantity\n" +
            "FROM (\n" +
            "         SELECT distinct date(ic1.created_date) date,\n" +
            "                         sum(ic1.amount) as     income,\n" +
            "                         sum(ic1.qty_in_group)  incomeQuantity,\n" +
            "                         0           as     outcome,\n" +
            "                         0           as     outcomeQuantity,\n" +
            "                0 as discount,\n" +
            "                0 as discountQuantity\n" +
            "         FROM (select distinct nic.* from cargos nc inner join income_cargos nic on nic.id = nc.income_cargo_id where nc.status <> 'RETURNED') ic1 \n" +
            "         WHERE client_id = :clientId and date(ic1.created_date) between :from and :to\n" +
            "         group by date(ic1.created_date)\n" +
            "         UNION\n" +
            "         SELECT distinct date(acit.created_date)    date,\n" +
            "                         0                    as income,\n" +
            "                         0                       incomeQuantity,\n" +
            "                         sum(acit.actual_amount) as outcome,\n" +
            "                         count(acit.cargoQuantity) as outcomeQuantity,\n" +
            "                0 as discount,\n" +
            "                0 as discountQuantity\n" +
            "         FROM (Select a.actual_amount as actual_amount, count (c3) as cargoQuantity, a.created_date as created_date " +
            "               FROM application_cargo_issues aci " +
            "               JOIN applications a on aci.id = a.id " +
            "               JOIN cargos c3 on aci.id = c3.application_id " +
            "               WHERE aci.client_id = :clientId and date(a.created_date) between :from and :to " +
            "               and a.status = 'ISSUED' " +
            "               group by a.id ) acit" +
//            "               application_cargo_issues aci\n" +
//            "                  JOIN applications a on aci.id = a.id\n" +
//            "                  JOIN cargos c3 on aci.id = c3.application_id\n" +
//            "         WHERE aci.client_id = :clientId and date(a.created_date) between :from and :to\n" +
//            "           and a.status = 'ISSUED'\n" +
            "         group by date(acit.created_date)\n" +
            "UNION\n" +
            "         SELECT date(ic.created_date),\n" +
            "                0 as income,\n" +
            "                0 as incomeQuantity,\n" +
            "                0 as outcome,\n" +
            "                0 as outcomeQuantity,\n" +
            "                sum(discount) as discount,\n" +
            "                count(c2) as discountQuantity\n" +
            "         from income_cargos ic\n" +
            "                  JOIN cargos c2 on ic.id = c2.income_cargo_id\n" +
            "         WHERE client_id = :clientId\n" +
            "           AND ic.discount != 0 AND date(ic.created_date) between :from and :to\n" +
            "         group by date(ic.created_date)" +
            "     ) a\n" +
            "group by a.date", nativeQuery = true)
    Page<ClientReconciliationProjection> getClientReconciliation(Long clientId, Date from, Date to, Pageable pageable);
}
