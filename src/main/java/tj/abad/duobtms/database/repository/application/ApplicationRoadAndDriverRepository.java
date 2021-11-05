package tj.abad.duobtms.database.repository.application;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.Road;
import tj.abad.duobtms.database.model.application.ApplicationRoadAndDriver;
import tj.abad.duobtms.database.model.application.ApplicationType;
import tj.abad.duobtms.database.projection.ApplicationRoadAndDriverProjection;

import java.time.LocalDateTime;

public interface ApplicationRoadAndDriverRepository extends ApplicationBasedRepository<ApplicationRoadAndDriver> {
    ApplicationRoadAndDriver getTopByRoadAndTypeOrderByIdDesc(Road road, ApplicationType type);

    @Query("SELECT distinct a FROM ApplicationRoadAndDriver a")
    Page<ApplicationRoadAndDriverProjection> getAllApplication(Pageable pageable);

    Page<ApplicationRoadAndDriverProjection> findAllByUpdatedDateBetween(LocalDateTime from, LocalDateTime to, Pageable pageable);

//    Page<ApplicationRoadAndDriverProjection> findAllByUpdatedDateBetweenAndStatus(LocalDateTime from, LocalDateTime to, ApplicationStatus status);

    @Query("SELECT a FROM ApplicationRoadAndDriver a WHERE a.id = :id")
    ApplicationRoadAndDriverProjection getApplicationById(Long id);
}
