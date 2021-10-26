package tj.abad.duobtms.database.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.database.model.EmployeeAccount;
import tj.abad.duobtms.database.model.EmployeeAccountType;
import tj.abad.duobtms.response.EmployeeAccountDetailProjection;

import java.time.LocalDateTime;
import java.util.List;

public interface EmployeeAccountRepository extends JpaRepository<EmployeeAccount, Long>, JpaSpecificationExecutor<EmployeeAccount> {
    List<EmployeeAccountDetailProjection> findAllByEmployeeIdAndCreatedDateBetweenAndType(Long employeeId, LocalDateTime from, LocalDateTime to, EmployeeAccountType type);
    List<EmployeeAccountDetailProjection> findAllByEmployeeIdAndType(Long employeeId, EmployeeAccountType type);
    List<EmployeeAccountDetailProjection> findAllByEmployeeIdAndCreatedDateBetween(Long employeeId, LocalDateTime from, LocalDateTime to);
    List<EmployeeAccountDetailProjection> findAllByEmployeeId(Long employeeId);

    EmployeeAccountDetailProjection findEmployeeAccountById(Long id);
}
