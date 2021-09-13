package tj.abad.duobtms.mapper;

import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;
import tj.abad.duobtms.database.model.FuelTransaction;
import tj.abad.duobtms.database.model.User;
import tj.abad.duobtms.database.repository.TruckRepository;
import tj.abad.duobtms.request.RequestIncomeFuel;
import tj.abad.duobtms.request.RequestOutcomeFuel;
import tj.abad.duobtms.request.RequestTransfusionFuel;
import tj.abad.duobtms.response.FuelTransactionResponse;

import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public abstract class FuelTransactionMapper {

    @Autowired
    protected TruckRepository truckRepository;

    @Mappings({
            @Mapping(target = "type", expression = "java(tj.abad.duobtms.database.model.TypeFuelTransaction.INCOME)"),
            @Mapping(target = "employee", expression = "java(employeeEntity(employee))")
    })
    public abstract FuelTransaction toEntity(RequestIncomeFuel incomeFuel, @Context User employee);

    @Mappings({
            @Mapping(target = "type", expression = "java(tj.abad.duobtms.database.model.TypeFuelTransaction.OUTCOME)"),
            @Mapping(target = "employee", expression = "java(employeeEntity(employee))"),
            @Mapping(target = "toTruck", expression = "java(truckRepository.findById(outcomeFuel.getToTruck()).orElseThrow(() " +
                    "-> new tj.abad.duobtms.exception.EntityNotFoundException(\"Entity with \" + outcomeFuel.getToTruck() + \"not found\")))")
    })
    public abstract FuelTransaction toEntity(RequestOutcomeFuel outcomeFuel, @Context User employee);

    @Mappings({
            @Mapping(target = "type", expression = "java(tj.abad.duobtms.database.model.TypeFuelTransaction.TRANSFUSION)"),
            @Mapping(target = "employee", expression = "java(employeeEntity(employee))"),
            @Mapping(target = "fromTruck", expression = "java(truckRepository.findById(transfusionFuel.getFromTruck()).orElseThrow(() " +
                    "-> new tj.abad.duobtms.exception.EntityNotFoundException(\"Entity with \" + transfusionFuel.getFromTruck() + \"not found\")))"),
            @Mapping(target = "toTruck", expression = "java(truckRepository.findById(transfusionFuel.getToTruck()).orElseThrow(() " +
                    "-> new tj.abad.duobtms.exception.EntityNotFoundException(\"Entity with \" + transfusionFuel.getToTruck() + \"not found\")))"),
    })
    public abstract FuelTransaction toEntity(RequestTransfusionFuel transfusionFuel, @Context User employee);

    @Mappings({
            @Mapping(target = "date", source = "updatedDate", dateFormat = "dd.MM.yyyy"),
            @Mapping(target = "fromTruck", source = "fromTruck.number"),
            @Mapping(target = "toTruck", source = "toTruck.number"),
            @Mapping(target = "roles", expression = "java(getRoles(employee))"),
    })
    @ValueMapping(target = "type", source = "type")
    public abstract FuelTransactionResponse toResponse(FuelTransaction source, @Context User employee);


    protected User employeeEntity(@Context User employee) {
        return employee;
    }

    protected String getRoles(@Context User employee) {
        var roles = employee.getRoles();
        if (roles.isEmpty()) {
            return null;
        }
        return roles.stream().map(role -> role.getName()).collect(Collectors.joining(", "));
    }
}
