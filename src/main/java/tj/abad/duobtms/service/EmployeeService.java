package tj.abad.duobtms.service;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import tj.abad.duobtms.database.projection.EmployeeOptionProjection;
import tj.abad.duobtms.dto.EmployeeDto;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.List;

public interface EmployeeService {
    EmployeeDto save(EmployeeDto dto) throws DuplicateKeyException;

    EmployeeDto update(EmployeeDto dto) throws DuplicateKeyException;

    void delete(Long employeeId);

    Page<EmployeeDto> getAll(GetAllRequestParams requestParams);

    List<EmployeeOptionProjection> getAll();

    EmployeeDto getById(Long employeeId);
}
