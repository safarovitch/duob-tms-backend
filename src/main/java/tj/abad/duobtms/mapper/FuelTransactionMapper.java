package tj.abad.duobtms.mapper;

import org.mapstruct.*;
import org.springframework.beans.factory.annotation.Autowired;
import tj.abad.duobtms.database.model.FuelTransaction;
import tj.abad.duobtms.database.model.Role;
import tj.abad.duobtms.database.model.User;
import tj.abad.duobtms.database.repository.TruckRepository;
import tj.abad.duobtms.request.RequestIncomeFuel;
import tj.abad.duobtms.request.RequestOutcomeFuel;
import tj.abad.duobtms.request.RequestTransfusionFuel;
import tj.abad.duobtms.response.FuelTransactionResponse;

import java.util.Collections;
import java.util.Set;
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
            @Mapping(target = "toTruck", expression = "java(truckRepository.getOne(outcomeFuel.getToTruckId()))")
    })
    public abstract FuelTransaction toEntity(RequestOutcomeFuel outcomeFuel, @Context User employee);

    @Mappings({
            @Mapping(target = "type", expression = "java(tj.abad.duobtms.database.model.TypeFuelTransaction.TRANSFUSION)"),
            @Mapping(target = "employee", expression = "java(employeeEntity(employee))"),
            @Mapping(target = "fromTruck", expression = "java(truckRepository.getOne(transfusionFuel.getFromTruckId()))"),
            @Mapping(target = "toTruck", expression = "java(truckRepository.getOne(transfusionFuel.getToTruckId()))"),
    })
    public abstract FuelTransaction toEntity(RequestTransfusionFuel transfusionFuel, @Context User employee);

    @Mappings({
            @Mapping(target = "createdDate", source = "updatedDate", dateFormat = "dd.MM.yyyy"),
            @Mapping(target = "fromTruck", source = "fromTruck.number"),
            @Mapping(target = "toTruck", source = "toTruck.number"),
            @Mapping(target = "roles", expression = "java(getRoles(employee))"),
    })
    @ValueMapping(target = "type", source = "type")
    public abstract FuelTransactionResponse toResponse(FuelTransaction source, @Context User employee);


    protected User employeeEntity(@Context User employee) {
        return employee;
    }

    protected Set<String> getRoles(@Context User employee) {
        var roles = employee.getRoles();
        if (roles.isEmpty()) {
            return Collections.emptySet();
        }
        return roles.stream().map(Role::getName).collect(Collectors.toSet());
    }
}
