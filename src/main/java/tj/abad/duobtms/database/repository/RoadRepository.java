package tj.abad.duobtms.database.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.Road;
import tj.abad.duobtms.database.projection.RoadWithBalanceResponse;
import tj.abad.duobtms.response.RoadProjection;
import tj.abad.duobtms.sync.projection.RoadSyncProjection;

import java.time.LocalDateTime;
import java.util.List;

public interface RoadRepository extends JpaRepository<Road, Long>, JpaSpecificationExecutor<Road> {

    @Query("SELECT r FROM Road r ORDER BY r.id desc")
    Page<RoadProjection> findAllRoads(Pageable pageable);

    RoadProjection findRoadById(Long id);

    List<RoadSyncProjection> findAllByUpdatedDateAfter(LocalDateTime updated);
    List<RoadWithBalanceResponse> findAllByStatusIsFalse();
}
