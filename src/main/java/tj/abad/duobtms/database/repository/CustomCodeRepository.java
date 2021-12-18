package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.CustomCode;
import tj.abad.duobtms.database.model.Product;
import tj.abad.duobtms.sync.projection.CustomsCodeProjection;

import java.time.LocalDateTime;
import java.util.List;

public interface CustomCodeRepository extends JpaRepository<CustomCode, Long>, JpaSpecificationExecutor<CustomCode> {
    List<CustomsCodeProjection> findAllByUpdatedDateAfter(LocalDateTime updated);

    CustomCode getByDefaultValueIsTrueAndProductIs(Product product);
}
