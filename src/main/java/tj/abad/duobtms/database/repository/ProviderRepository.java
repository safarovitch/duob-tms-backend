package tj.abad.duobtms.database.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.Provider;
import tj.abad.duobtms.sync.projection.ProviderProjection;

import java.time.LocalDateTime;
import java.util.List;

public interface ProviderRepository extends JpaRepository<Provider, Long>, JpaSpecificationExecutor<Provider> {
    List<ProviderProjection> findAllByUpdatedDateAfter(LocalDateTime updated);
}
