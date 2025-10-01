package tj.abad.duobtms.database.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.Provider;
import tj.abad.duobtms.sync.projection.ProviderProjection;

import java.time.LocalDateTime;
import java.util.List;

public interface ProviderRepository extends JpaRepository<Provider, Long>, JpaSpecificationExecutor<Provider> {
    @Query(value = "select p.*, p.updated_date as updatedDate, p.phone_number as phoneNumber from providers p" +
            " where p.updated_date >= :updated order by p.updated_date", nativeQuery = true)
    List<ProviderProjection> findAllByUpdatedDateAfter(LocalDateTime updated);

    <T> List<T> findAllProjectedBy(Class<T> tClass);
}
