package tj.abad.duobtms.database.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tj.abad.duobtms.database.model.Road;
import tj.abad.duobtms.database.model.RoadStatus;
import tj.abad.duobtms.database.projection.RoadWithBalanceResponse;
import tj.abad.duobtms.response.RoadProjection;
import tj.abad.duobtms.sync.projection.RoadSyncProjection;

import java.time.LocalDate;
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

    long countByStatus(RoadStatus status);

    long countByCreatedDateBetween(LocalDateTime startDate, LocalDateTime endDate);

    @Query(value = "SELECT TO_CHAR(r.created_date, 'YYYY-MM') as month, COUNT(*) as shipments, COALESCE(SUM(ic.amount), 0) as revenue " +
            "FROM roads r LEFT JOIN cargos c ON r.id = c.road_id LEFT JOIN income_cargos ic ON c.income_cargo_id = ic.id " +
            "WHERE r.created_date BETWEEN :startDate AND :endDate " +
            "GROUP BY TO_CHAR(r.created_date, 'YYYY-MM') " +
            "ORDER BY month", nativeQuery = true)
    List<Object[]> getMonthlyStatistics(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    @Query(value = "SELECT r.road as route, COUNT(*) as shipments, COALESCE(SUM(ic.amount), 0) as revenue " +
            "FROM roads r LEFT JOIN cargos c ON r.id = c.road_id LEFT JOIN income_cargos ic ON c.income_cargo_id = ic.id " +
            "WHERE r.created_date BETWEEN :startDate AND :endDate " +
            "GROUP BY r.road " +
            "ORDER BY shipments DESC " +
            "LIMIT 5", nativeQuery = true)
    List<Object[]> getTopRoutes(@Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
}
