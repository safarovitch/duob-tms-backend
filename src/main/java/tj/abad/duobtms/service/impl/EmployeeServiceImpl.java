package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.database.repository.EmployeeRepository;
import tj.abad.duobtms.database.specification.EmployeeSpecification;
import tj.abad.duobtms.dto.EmployeeDto;
import tj.abad.duobtms.mapper.EmployeeMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.EmployeeService;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    @Override
    public EmployeeDto save(EmployeeDto dto) {
        var employee = employeeRepository.save(EmployeeMapper.INSTANCE.employeeDtoToEmployee(dto, bCryptPasswordEncoder));

        return EmployeeMapper.INSTANCE.employeeToEmployeeDto(employee);
    }

    @Override
    public EmployeeDto update(EmployeeDto dto) {
        var newEmployee = employeeRepository.save(EmployeeMapper.INSTANCE.employeeDtoToEmployee(dto, bCryptPasswordEncoder));
        return EmployeeMapper.INSTANCE.employeeToEmployeeDto(newEmployee);
    }

    @Override
    public void delete(Long employeeId) {
        var employee = employeeRepository.getById(employeeId);
        employee.setDeleted(true);
        employeeRepository.save(employee);
    }

    @Override
    public Page<EmployeeDto> getAll(GetAllRequestParams requestParams) {
        Specification<Employee> specification = EmployeeSpecification.getSpecification(requestParams.getExtraParams());

        var employees = employeeRepository.findAll(specification, requestParams.page());
        return employees.map(EmployeeMapper.INSTANCE::employeeToEmployeeDto);
    }
}
