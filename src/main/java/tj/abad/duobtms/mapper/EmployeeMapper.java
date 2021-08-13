package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.dto.EmployeeDto;
import tj.abad.duobtms.dto.RoleDto;

import java.util.stream.Collectors;


@Mapper
public interface EmployeeMapper {
    public static final EmployeeMapper INSTANCE = Mappers.getMapper(EmployeeMapper.class);

    default EmployeeDto employeeToEmployeeDto(Employee employee) {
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
        employeeDto.code(employee.getCode());
        employeeDto.createDate(employee.getCreatedDate());
        employeeDto.updateDate(employee.getUpdatedDate());
//        employeeDto.roles(employee.getRoles().stream().map(role ->
//                new RoleDto(role.getId(), role.getName())).collect(Collectors.toList()));
        return employeeDto.build();
    }

    default Employee employeeDtoToEmployee(EmployeeDto employeeDto, BCryptPasswordEncoder passwordEncoder) {
        if (employeeDto == null) {
            return null;
        }

        Employee.EmployeeBuilder employee = Employee.employeeBuilder();

        employee.id(employeeDto.getId());
        employee.deleted(false);
        employee.name(employeeDto.getName());
        employee.username(employeeDto.getUsername());
        employee.code(employeeDto.getCode());
        employee.password(passwordEncoder.encode(employeeDto.getPassword()));
        employee.phoneNumber(employeeDto.getPhoneNumber());
        employee.createdDate(employeeDto.getCreatedDate());
        employee.updatedDate(employeeDto.getUpdatedDate());
        employee.birthdate(employeeDto.getBirthdate());
        employee.address(employeeDto.getAddress());

        return employee.build();
    }
}
