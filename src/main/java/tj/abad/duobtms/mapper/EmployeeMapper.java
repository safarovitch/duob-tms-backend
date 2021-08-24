package tj.abad.duobtms.mapper;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Component;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.dto.EmployeeDto;
import tj.abad.duobtms.dto.RoleDto;

import java.util.stream.Collectors;

@Component
public class EmployeeMapper {

    private final WarehouseRepository warehouseRepository;
    private final WarehouseMapper warehouseMapper;

    public EmployeeMapper(WarehouseRepository warehouseRepository, WarehouseMapper warehouseMapper) {
        this.warehouseRepository = warehouseRepository;
        this.warehouseMapper = warehouseMapper;
    }

    public EmployeeDto employeeToEmployeeDto(Employee employee) {
        if (employee == null) {
            return null;
        }

        var employeeDto = EmployeeDto.employeeDtoBuilder();

        employeeDto.id(employee.getId());
        employeeDto.name(employee.getName());
        employeeDto.username(employee.getUsername());
        employeeDto.birthdate(employee.getBirthdate());
        employeeDto.phoneNumber(employee.getPhoneNumber());
        employeeDto.address(employee.getAddress());
        employeeDto.avatar(employee.getAvatar());
        employeeDto.code(employee.getCode());
        employeeDto.createDate(employee.getCreatedDate());
        employeeDto.updateDate(employee.getUpdatedDate());
        employeeDto.roles(employee.getRoles().stream().map(role ->
                new RoleDto(role.getId(), role.getName())).collect(Collectors.toList()));
        if (employee.getWarehouse() != null)
            employeeDto.warehouseDto(warehouseMapper.warehouseToWarehouseDto(employee.getWarehouse()));
        return employeeDto.build();
    }

    public Employee employeeDtoToEmployee(EmployeeDto employeeDto, BCryptPasswordEncoder passwordEncoder) {
        if (employeeDto == null) {
            return null;
        }

        Employee.EmployeeBuilder employee = Employee.employeeBuilder();

        employee.id(employeeDto.getId());
        employee.deleted(false);
        employee.name(employeeDto.getName());
        employee.username(employeeDto.getUsername());
        employee.code(employeeDto.getCode());
        if (employeeDto.getPassword() != null)
            employee.password(passwordEncoder.encode(employeeDto.getPassword()));
        employee.phoneNumber(employeeDto.getPhoneNumber());
        employee.createdDate(employeeDto.getCreatedDate());
        employee.updatedDate(employeeDto.getUpdatedDate());
        employee.birthdate(employeeDto.getBirthdate());
        employee.address(employeeDto.getAddress());
        if (employeeDto.getWarehouseId() != null)
            employee.warehouse(warehouseRepository.getById(employeeDto.getWarehouseId()));

        return employee.build();
    }
}
