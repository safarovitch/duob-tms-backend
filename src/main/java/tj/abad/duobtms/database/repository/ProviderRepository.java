package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tj.abad.duobtms.database.model.Provider;

public interface ProviderRepository extends JpaRepository<Provider, Long> {
}
