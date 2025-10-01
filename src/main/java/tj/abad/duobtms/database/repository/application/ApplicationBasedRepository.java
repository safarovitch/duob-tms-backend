package tj.abad.duobtms.database.repository.application;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.NoRepositoryBean;
import tj.abad.duobtms.database.model.application.Application;

import javax.persistence.Tuple;

@NoRepositoryBean
public interface ApplicationBasedRepository<T extends Application> extends JpaRepository<T, Long>, JpaSpecificationExecutor<T> {
    @Query(value = "select a.images as image from Application a where a.id=:id")
    Tuple getImageNameById(long id);
}
