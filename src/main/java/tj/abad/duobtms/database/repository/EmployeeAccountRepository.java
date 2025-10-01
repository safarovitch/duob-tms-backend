package tj.abad.duobtms.database.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.database.model.EmployeeAccount;
import tj.abad.duobtms.database.model.EmployeeAccountType;
import tj.abad.duobtms.response.EmployeeAccountDetailProjection;

import java.time.LocalDateTime;
import java.util.List;

public interface EmployeeAccountRepository extends JpaRepository<EmployeeAccount, Long>, JpaSpecificationExecutor<EmployeeAccount> {
    Page<EmployeeAccountDetailProjection> findAllByEmployeeIdAndUpdatedDateBetweenAndType(Long employeeId, LocalDateTime from, LocalDateTime to, EmployeeAccountType type, Pageable pageable);
    Page<EmployeeAccountDetailProjection> findAllByEmployeeIdAndType(Long employeeId, EmployeeAccountType type, Pageable pageable);
    Page<EmployeeAccountDetailProjection> findAllByEmployeeIdAndUpdatedDateBetween(Long employeeId, LocalDateTime from, LocalDateTime to, Pageable pageable);
    Page<EmployeeAccountDetailProjection> findAllByEmployeeId(Long employeeId, Pageable pageable);

    EmployeeAccountDetailProjection findEmployeeAccountById(Long id);
}
