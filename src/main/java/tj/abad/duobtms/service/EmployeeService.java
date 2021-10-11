package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;
import tj.abad.duobtms.database.projection.EmployeeOptionProjection;
import tj.abad.duobtms.dto.EmployeeDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.util.List;

public interface EmployeeService {
    EmployeeDto save(EmployeeDto dto) throws DuplicateException;

    EmployeeDto update(EmployeeDto dto) throws DuplicateException;

    void delete(Long employeeId);

    Page<EmployeeDto> getAll(GetAllRequestParams requestParams);

    List<EmployeeOptionProjection> getAll();

    EmployeeDto getById(Long employeeId);
}
