package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import tj.abad.duobtms.database.model.Application;

import javax.persistence.Tuple;

public interface ApplicationRepository extends JpaRepository<Application, Long>,
        JpaSpecificationExecutor<Application> {
    @Query(value = "select a.imageName as image from Application a where a.id=:id")
    Tuple getImageNameById(long id);
}
