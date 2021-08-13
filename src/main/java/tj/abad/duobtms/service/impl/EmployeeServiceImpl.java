package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.database.model.Role;
import tj.abad.duobtms.database.repository.EmployeeRepository;
import tj.abad.duobtms.database.repository.RoleRepository;
import tj.abad.duobtms.database.specification.EmployeeSpecification;
import tj.abad.duobtms.dto.EmployeeDto;
import tj.abad.duobtms.mapper.EmployeeMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.EmployeeService;

import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final RoleRepository roleRepository;

    Employee apply(Employee employee, EmployeeDto employeeDto, BCryptPasswordEncoder passwordEncoder) {
        if (employeeDto == null) {
            return null;
        }
        employee.setAddress(employeeDto.getAddress());
        employee.setBirthdate(employeeDto.getBirthdate());
        employee.setPhoneNumber(employeeDto.getPhoneNumber());
        employee.setUsername(employeeDto.getUsername());
        employee.setName(employeeDto.getName());
        employee.setCreatedDate(null);
        employee.setUpdatedDate(employeeDto.getUpdateDate());
        employee.setCode(employeeDto.getCode());
        if (employeeDto.getPassword() != null) {
            employee.setPassword(passwordEncoder.encode(employeeDto.getPassword()));
        }

        return employee;
    }

    @Override
    public EmployeeDto save(EmployeeDto dto) {
        var employee = EmployeeMapper.INSTANCE.employeeDtoToEmployee(dto, bCryptPasswordEncoder);
        employee.setRoles(Set.copyOf(roleRepository.findAllByIdIn(dto.getRolesId())));
        return EmployeeMapper.INSTANCE.employeeToEmployeeDto(employeeRepository.save(employee));
    }

    @Override
    public EmployeeDto update(EmployeeDto dto) {
        var oldEmployee = employeeRepository.findById(dto.getId());
        var employee = apply(oldEmployee.get(), dto, bCryptPasswordEncoder);
        var roles = roleRepository.findAllByIdIn(dto.getRolesId());
//        employee.getRoles().clear();
//        employee.getRoles().addAll(roles);
        employee.setRoles(new HashSet<>(roles));
        return EmployeeMapper.INSTANCE.employeeToEmployeeDto(employeeRepository.save(employee));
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
