package tj.abad.duobtms.service;

import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;
import tj.abad.duobtms.database.model.EmployeeAccount;
import tj.abad.duobtms.database.model.EmployeeAccountType;
import tj.abad.duobtms.request.EmployeeAccountGetRequest;
import tj.abad.duobtms.request.EmployeeAccountRequest;
import tj.abad.duobtms.response.EmployeeAccountDetailProjection;
import tj.abad.duobtms.response.EmployeeAccountProjection;
import tj.abad.duobtms.response.ImageResponse;

import java.time.LocalDateTime;
import java.util.List;

public interface EmployeeAccountService {
    EmployeeAccountDetailProjection save(EmployeeAccountRequest employeeAccountRequest);

    EmployeeAccountDetailProjection update(EmployeeAccountRequest employeeAccountRequest);

    void delete(Long employeeAccountId);

    List<EmployeeAccountProjection> getAll();

    Page<EmployeeAccountDetailProjection> getAllByEmployeeId(Long employeeId, EmployeeAccountGetRequest request);

    void cashierConfirmation(Long employeeAccountId);

    void adminConfirmation(Long employeeAccountId);

    ImageResponse uploadFile(MultipartFile file, Long employeeAccountId);

    void deleteFile(Long employeeAccountId);

    Resource loadFile(String fileName);
}
