package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tj.abad.duobtms.database.model.User;

import java.util.List;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);

    User findByCode(String code);

    User findByUsernameAndIdNotIn(String username, List<Long> id);

    User findByCodeAndIdNotIn(String code, List<Long> id);
}
