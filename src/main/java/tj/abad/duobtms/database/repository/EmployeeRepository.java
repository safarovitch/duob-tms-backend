package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.Employee;

import java.util.List;

public interface EmployeeRepository extends JpaRepository<Employee, Long>, JpaSpecificationExecutor<Employee> {
    Employee findByUsername(String username);

    Employee findByCode(String code);

    Employee findByUsernameAndIdNotIn(String username, List<Long> ids);

    Employee findByCodeAndIdNotIn(String code, List<Long> ids);
}
