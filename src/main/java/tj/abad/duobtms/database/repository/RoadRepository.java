package tj.abad.duobtms.database.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tj.abad.duobtms.database.model.Road;
import tj.abad.duobtms.database.model.RoadStatus;
import tj.abad.duobtms.database.projection.RoadWithBalanceResponse;
import tj.abad.duobtms.response.RoadForInvoiceProjection;
import tj.abad.duobtms.response.RoadProjection;
import tj.abad.duobtms.sync.projection.RoadSyncProjection;

import javax.persistence.Tuple;
import javax.transaction.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

public interface RoadRepository extends JpaRepository<Road, Long>, JpaSpecificationExecutor<Road> {

    @Query("SELECT r FROM Road r ORDER BY r.id desc")
    Page<RoadProjection> findAllRoads(Pageable pageable);

    RoadProjection findRoadById(Long id);

    @Query(value = "select r.* , r.private_truck_number as privateTruckNumber, r.container_number as containerNumber," +
            " r.private_truck as privateTruck, r.updated_date as updatedDate, t.number as truckNumber,tr.number as trailerNumber " +
            " from roads r  left join trucks t on t.id = r.truck_id\n" +
            "left join trailers tr on tr.id = t.trailer_id where r.updated_date>= :updated order by r.updated_date", nativeQuery = true)
    List<RoadSyncProjection> findAllByUpdatedDateAfter(LocalDateTime updated);


    @Query(value = "select r.* , r.private_truck_number as privateTruckNumber, r.container_number as containerNumber," +
            " r.private_truck as privateTruck, r.updated_date as updatedDate, t.number as truckNumber,tr.number as trailerNumber " +
            " from roads r  left join trucks t on t.id = r.truck_id\n" +
            "left join trailers tr on tr.id = t.trailer_id where r.archived = false and r.updated_date>= :updated order by r.updated_date", nativeQuery = true)
    List<RoadSyncProjection> findAllByFirstTime(LocalDateTime updated);

    List<RoadWithBalanceResponse> findAllByStatus(RoadStatus status);

    @Query("SELECT distinct r FROM Road r WHERE r.invoices.size = 0 AND r.status = :status")
    List<RoadForInvoiceProjection> findAllWithoutInvoice(RoadStatus status);

    boolean existsByTruckIdAndStatusNotIn(Long truckId, List<RoadStatus> statuses);

    @Query("select r.id as id, r.status as status from Road r where r.id= :id")
    Optional<Tuple> getOnlyStatusById(Long id);

    @Transactional
    @Query(value = "update Road r set r.status = :status, r.updatedDate= :updatedDate where r.id= :id")
    @Modifying
    void changeStatus(@Param("id") Long id, @Param("updatedDate") LocalDateTime updatedDate, @Param("status") RoadStatus status);

}
