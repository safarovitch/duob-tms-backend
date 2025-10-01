package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.database.model.Role;
import tj.abad.duobtms.database.projection.EmployeeOptionProjection;
import tj.abad.duobtms.database.repository.EmployeeRepository;
import tj.abad.duobtms.database.repository.RoleRepository;
import tj.abad.duobtms.database.repository.UserRepository;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.database.specification.EmployeeSpecification;
import tj.abad.duobtms.dto.EmployeeDto;
import tj.abad.duobtms.mapper.EmployeeMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.EmployeeService;
import tj.abad.duobtms.service.FileStorageService;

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
    private final FileStorageService fileStorageService;
    private final WarehouseRepository warehouseRepository;
    private final UserRepository userRepository;

    @Override
    public EmployeeDto save(EmployeeDto dto) throws DuplicateKeyException {
        var employee = employeeMapper.employeeDtoToEmployee(dto);
        employee.setPassword(bCryptPasswordEncoder.encode(dto.getPassword()));

        if (userRepository.findByUsername(dto.getUsername()) != null) {
            throw new DuplicateKeyException(dto.getUsername());
        }
        if (userRepository.findByCode(dto.getCode()) != null) {
            throw new DuplicateKeyException(dto.getCode());
        }
        if (!dto.getRolesId().isEmpty())
            employee.setRoles(Set.copyOf(roleRepository.findAllByIdIn(dto.getRolesId())));
        return employeeMapper.employeeToEmployeeDto(employeeRepository.save(employee));

    }

    @Override
    public EmployeeDto update(EmployeeDto dto) throws DuplicateKeyException {
        var oldEmployee = employeeRepository.findById(dto.getId());

        if (userRepository.findByUsernameAndIdNotIn(dto.getUsername(), List.of(dto.getId())) != null) {
            throw new DuplicateKeyException(dto.getUsername());
        }
        if (userRepository.findByCodeAndIdNotIn(dto.getCode(), List.of(dto.getId())) != null) {
            throw new DuplicateKeyException(dto.getCode());
        }
        var employee = apply(oldEmployee.get(), dto);
        if (!dto.getRolesId().isEmpty()) {
            var roles = roleRepository.findAllByIdIn(dto.getRolesId());
            employee.setRoles(new HashSet<>(roles));
        }
        return employeeMapper.employeeToEmployeeDto(employeeRepository.save(employee));

    }

    @Override
    public void delete(Long employeeId) {
        employeeRepository.deleteById(employeeId);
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

    @Override
    public List<EmployeeOptionProjection> getAll() {
        return employeeRepository.findBy(EmployeeOptionProjection.class);
    }

    @Override
    public EmployeeDto getById(Long employeeId) {
        return employeeMapper.employeeToEmployeeDto(employeeRepository.getById(employeeId));
    }

    Employee apply(Employee employee, EmployeeDto employeeDto) {
        if (employeeDto == null) {
            return null;
        }
        employee.setAddress(employeeDto.getAddress());
        employee.setBirthdate(employeeDto.getBirthdate());
        employee.setPhoneNumber(employeeDto.getPhoneNumber());
        employee.setUsername(employeeDto.getUsername());
        employee.setName(employeeDto.getName());
        employee.setAccountability(employeeDto.isAccountability());
        employee.setCreatedDate(null);
        employee.setUpdatedDate(employeeDto.getUpdatedDate());
        employee.setCode(employeeDto.getCode());
        if (employeeDto.getPassword() != null) {
            employee.setPassword(bCryptPasswordEncoder.encode(employeeDto.getPassword()));
        }
        if (employeeDto.getWarehouseId() != null)
            employee.setWarehouse(warehouseRepository.getById(employeeDto.getWarehouseId()));

        return employee;
    }
}
