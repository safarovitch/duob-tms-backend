package tj.abad.duobtms.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.dto.EmployeeDto;
import tj.abad.duobtms.dto.RoleDto;

import java.math.BigDecimal;
import java.util.stream.Collectors;

@Component
public class EmployeeMapper {
    @Autowired
    private WarehouseRepository warehouseRepository;
    @Autowired
    private WarehouseMapper warehouseMapper;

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
        employeeDto.accountability(employee.isAccountability());
        employeeDto.address(employee.getAddress());
        employeeDto.avatar(employee.getAvatar());
        employeeDto.code(employee.getCode());
        employeeDto.secondaryBalance(employee.getSecondaryBalance());
        employeeDto.balanceUSD(employee.getBalanceUSD());
        employeeDto.createdDate(employee.getCreatedDate());
        employeeDto.updatedDate(employee.getUpdatedDate());
        employeeDto.roles(employee.getRoles().stream().map(role ->
                new RoleDto(role.getId(), role.getName())).collect(Collectors.toList()));
        if (employee.getWarehouse() != null) {
            employeeDto.warehouseDto(warehouseMapper.toDto(employee.getWarehouse()));
            employeeDto.secondaryMoneyUnit(employee.getWarehouse().getSecondaryMoneyUnit());
        }
        return employeeDto.build();
    }

    public Employee employeeDtoToEmployee(EmployeeDto employeeDto) {
        if (employeeDto == null) {
            return null;
        }

        Employee.EmployeeBuilder employee = Employee.employeeBuilder();

        employee.id(employeeDto.getId());
        employee.deleted(false);
        employee.name(employeeDto.getName());
        employee.username(employeeDto.getUsername());
        employee.code(employeeDto.getCode());
        employee.phoneNumber(employeeDto.getPhoneNumber());
        employee.accountability(employeeDto.isAccountability());
        employee.createdDate(employeeDto.getCreatedDate());
        employee.updatedDate(employeeDto.getUpdatedDate());
        employee.birthdate(employeeDto.getBirthdate());
        employee.address(employeeDto.getAddress());
        employee.balanceUSD(BigDecimal.ZERO);
        employee.secondaryBalance(BigDecimal.ZERO);
        if (employeeDto.getWarehouseId() != null)
            employee.warehouse(warehouseRepository.getById(employeeDto.getWarehouseId()));

        return employee.build();
    }
}
