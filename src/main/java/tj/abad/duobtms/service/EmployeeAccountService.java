package tj.abad.duobtms.service;

import tj.abad.duobtms.database.model.EmployeeAccount;
import tj.abad.duobtms.database.model.EmployeeAccountType;
import tj.abad.duobtms.request.EmployeeAccountGetRequest;
import tj.abad.duobtms.request.EmployeeAccountRequest;
import tj.abad.duobtms.response.EmployeeAccountDetailProjection;
import tj.abad.duobtms.response.EmployeeAccountProjection;

import java.time.LocalDateTime;
import java.util.List;

public interface EmployeeAccountService {
    EmployeeAccountDetailProjection save(EmployeeAccountRequest employeeAccountRequest);

    EmployeeAccountDetailProjection update(EmployeeAccountRequest employeeAccountRequest);

    void delete(Long employeeAccountId);

    List<EmployeeAccountProjection> getAll();

    List<EmployeeAccountDetailProjection> getAllByEmployeeId(Long employeeId, EmployeeAccountGetRequest request);

    void cashierConfirmation(Long employeeAccountId);

    void adminConfirmation(Long employeeAccountId);
}
