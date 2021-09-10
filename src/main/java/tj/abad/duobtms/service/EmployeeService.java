package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.dto.EmployeeDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;

public interface EmployeeService {
    EmployeeDto save(EmployeeDto dto) throws DuplicateException;

    EmployeeDto update(EmployeeDto dto) throws DuplicateException;

    void delete(Long employeeId);

    Page<EmployeeDto> getAll(GetAllRequestParams requestParams);

    EmployeeDto getById(Long employeeId);
}
