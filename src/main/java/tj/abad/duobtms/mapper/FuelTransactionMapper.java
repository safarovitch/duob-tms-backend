package tj.abad.duobtms.mapper;

import org.mapstruct.*;
import tj.abad.duobtms.database.model.FuelTransaction;
import tj.abad.duobtms.database.model.User;
import tj.abad.duobtms.request.RequestIncomeFuel;
import tj.abad.duobtms.request.RequestOutcomeFuel;
import tj.abad.duobtms.request.RequestTransfusionFuel;
import tj.abad.duobtms.response.FuelTransactionResponse;

import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface FuelTransactionMapper {

    @Mappings({
            @Mapping(target = "type", expression = "java(tj.abad.duobtms.database.model.TypeFuelTransaction.INCOME)"),
            @Mapping(target = "employee", expression = "java(employeeEntity(employee))")
    })
    FuelTransaction toEntity(RequestIncomeFuel incomeFuel, @Context User employee);

    @Mappings({
            @Mapping(target = "type", expression = "java(tj.abad.duobtms.database.model.TypeFuelTransaction.OUTCOME)"),
            @Mapping(target = "employee", expression = "java(employeeEntity(employee))")
    })
    FuelTransaction toEntity(RequestOutcomeFuel outcomeFuel, @Context User employee);

    @Mappings({
            @Mapping(target = "type", expression = "java(tj.abad.duobtms.database.model.TypeFuelTransaction.TRANSFUSION)"),
            @Mapping(target = "employee", expression = "java(employeeEntity(employee))")
    })
    FuelTransaction toEntity(RequestTransfusionFuel transfusionFuel, @Context User employee);

    @Mappings({
            @Mapping(target = "date", source = "updatedDate", dateFormat = "dd.MM.yyyy"),
            @Mapping(target = "roles", expression = "java(getRoles(employee))")
    })
    @ValueMappings({
            @ValueMapping(target = "type", source = "type"),
            @ValueMapping(target = "fromTrack", source = "fromTrack"),
            @ValueMapping(target = "toTrack", source = "toTrack")
    })
    FuelTransactionResponse toResponse(FuelTransaction source, @Context User employee);


    default User employeeEntity(@Context User employee) {
        return employee;
    }

    default String getRoles(@Context User employee) {
        var roles = employee.getRoles();
        if (roles.isEmpty()) {
            return null;
        }
        return roles.stream().map(role -> role.getName()).collect(Collectors.joining(", "));
    }
}
