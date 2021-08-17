package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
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
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final RoleRepository roleRepository;
    private final EmployeeMapper employeeMapper;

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
        employee.setUpdatedDate(employeeDto.getUpdatedDate());
        employee.setCode(employeeDto.getCode());
        if (employeeDto.getPassword() != null) {
            employee.setPassword(passwordEncoder.encode(employeeDto.getPassword()));
        }

        return employee;
    }

    @Override
    public EmployeeDto save(EmployeeDto dto) {
        var employee = employeeMapper.employeeDtoToEmployee(dto, bCryptPasswordEncoder);
        employee.setRoles(Set.copyOf(roleRepository.findAllByIdIn(dto.getRolesId())));
        return employeeMapper.employeeToEmployeeDto(employeeRepository.save(employee));
    }

    @Override
    public EmployeeDto update(EmployeeDto dto) {
        var oldEmployee = employeeRepository.findById(dto.getId());
        var employee = apply(oldEmployee.get(), dto, bCryptPasswordEncoder);
        var roles = roleRepository.findAllByIdIn(dto.getRolesId());
        employee.setRoles(new HashSet<>(roles));
        return employeeMapper.employeeToEmployeeDto(employeeRepository.save(employee));
    }

    @Override
    public void delete(Long employeeId) {
        var employee = employeeRepository.getById(employeeId);
        employee.setDeleted(true);
        employeeRepository.save(employee);
    }

    @Override
    public Page<EmployeeDto> getAll(GetAllRequestParams requestParams) {
        List<Role> roles = null;
        if (!requestParams.getRolesId().isEmpty()) {
            roles = roleRepository.findAllByIdIn(requestParams.getRolesId());
        }

        var employees = employeeRepository.findAll(EmployeeSpecification.getSpecification(requestParams, roles), requestParams.page());
        return employees.map(employeeMapper::employeeToEmployeeDto);
    }
}
