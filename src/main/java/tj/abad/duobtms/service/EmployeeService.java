package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.EmployeeDto;
import tj.abad.duobtms.request.GetAllRequestParams;

public interface EmployeeService {
    EmployeeDto save(EmployeeDto dto);
    EmployeeDto update(EmployeeDto dto);
    void delete(Long employeeId);
    Page<EmployeeDto> getAll(GetAllRequestParams requestParams);
}
