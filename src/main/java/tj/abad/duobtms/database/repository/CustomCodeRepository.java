package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.CustomCode;

public interface CustomCodeRepository extends JpaRepository<CustomCode, Long>, JpaSpecificationExecutor<CustomCode> {
}
