package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.Trailer;

public interface TrailerRepository extends JpaRepository<Trailer, Long>, JpaSpecificationExecutor<Trailer> {
}
