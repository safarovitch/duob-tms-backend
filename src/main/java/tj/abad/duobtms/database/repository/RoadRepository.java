package tj.abad.duobtms.database.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.Road;
import tj.abad.duobtms.database.model.RoadStatus;
import tj.abad.duobtms.database.projection.RoadWithBalanceResponse;
import tj.abad.duobtms.response.RoadForInvoiceProjection;
import tj.abad.duobtms.response.RoadProjection;
import tj.abad.duobtms.sync.projection.RoadSyncProjection;

import java.time.LocalDateTime;
import java.util.List;

public interface RoadRepository extends JpaRepository<Road, Long>, JpaSpecificationExecutor<Road> {

    @Query("SELECT r FROM Road r ORDER BY r.id desc")
    Page<RoadProjection> findAllRoads(Pageable pageable);

    RoadProjection findRoadById(Long id);

    @Query(value = "select r.* , r.updated_date as updatedDate, t.number as truckNumber,tr.number as trailerNumber  from roads r  left join trucks t on t.id = r.truck_id\n" +
            "left join trailers tr on tr.id = t.trailer_id where r.updated_date>= :updated", nativeQuery = true)
    List<RoadSyncProjection> findAllByUpdatedDateAfter(LocalDateTime updated);

    List<RoadWithBalanceResponse> findAllByStatus(RoadStatus status);

    @Query("SELECT distinct r FROM Road r WHERE r.invoices.size = 0 AND r.status = :status")
    List<RoadForInvoiceProjection> findAllWithoutInvoice(RoadStatus status);
}
