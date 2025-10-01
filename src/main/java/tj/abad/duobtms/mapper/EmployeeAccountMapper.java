package tj.abad.duobtms.mapper;

import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;
import tj.abad.duobtms.database.model.EmployeeAccount;
import tj.abad.duobtms.database.repository.EmployeeAccountRepository;
import tj.abad.duobtms.database.repository.EmployeeRepository;
import tj.abad.duobtms.request.EmployeeAccountRequest;
import tj.abad.duobtms.response.EmployeeAccountProjection;

@Mapper(componentModel = "spring",
        uses = {
                EmployeeRepository.class,
                EmployeeAccountRepository.class
        },
        injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public abstract class EmployeeAccountMapper {
    @Autowired
    EmployeeRepository employeeRepository;

    @Mappings({
            @Mapping(ignore = true, target = "cashierConfirmation"),
            @Mapping(ignore = true, target = "adminConfirmation"),
            @Mapping(target = "employee", expression = "java(employeeRepository.getById(request.getEmployeeId()))"),
            @Mapping(target = "createdBy", expression = "java(tj.abad.duobtms.utils.SessionUtils.currentEmployee())"),
    })
    public abstract EmployeeAccount toEntity(EmployeeAccountRequest request);

    @Mappings({
            @Mapping(ignore = true, target = "cashierConfirmation"),
            @Mapping(ignore = true, target = "adminConfirmation"),
            @Mapping(ignore = true, target = "employee"),
            @Mapping(ignore = true, target = "createdBy")
    })
    public abstract EmployeeAccount apply(EmployeeAccountRequest request, @MappingTarget EmployeeAccount employeeAccount);
}
