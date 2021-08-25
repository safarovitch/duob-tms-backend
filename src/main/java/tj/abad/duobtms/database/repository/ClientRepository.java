package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.Client;

import java.util.List;

public interface ClientRepository extends JpaRepository<Client, Long>, JpaSpecificationExecutor<Client> {
    Client findByUsername(String username);

    Client findByCode(String code);

    Client findByUsernameAndIdNotIn(String username, List<Long> id);

    Client findByCodeAndIdNotIn(String code, List<Long> id);
}
