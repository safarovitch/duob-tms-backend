package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import tj.abad.duobtms.database.model.Truck;
import tj.abad.duobtms.dto.TruckDto;

@Mapper(componentModel = "spring")

public interface TruckMapper {

    @Mapping(target = "type", ignore = true)
    @Mapping(target = "residueOfTank", ignore = true)
    Truck truckDtoToTruck(TruckDto truckDto);

    @Mappings({
            @Mapping(target = "typeId", source = "type.id"),
            @Mapping(target = "type", source = "type.name"),
    })
    TruckDto truckToTruckDto(Truck truck);
}
