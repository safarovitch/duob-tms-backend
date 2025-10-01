package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.Trailer;

import java.util.List;

public interface TrailerRepository extends JpaRepository<Trailer, Long>, JpaSpecificationExecutor<Trailer> {
    <T> List<T> findAllProjectedBy(Class<T> projection);
}
