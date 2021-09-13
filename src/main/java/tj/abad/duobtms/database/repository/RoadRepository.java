package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.Road;

public interface RoadRepository extends JpaRepository<Road, Long>, JpaSpecificationExecutor<Road> {
}
