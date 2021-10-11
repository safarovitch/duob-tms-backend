package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tj.abad.duobtms.database.model.MoneyOnRoad;

import java.util.Optional;

public interface MoneyOnRoadRepository extends JpaRepository<MoneyOnRoad, Long> {

    Optional<MoneyOnRoad> findByApplicationId(Long applicationId);

}
