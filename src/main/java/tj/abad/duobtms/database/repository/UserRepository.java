package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tj.abad.duobtms.database.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}
