package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import tj.abad.duobtms.database.model.Truck;
import tj.abad.duobtms.dto.TruckDto;
import tj.abad.duobtms.dto.TruckGetDto;

@Mapper(componentModel = "spring")

public interface TruckMapper {

    Truck truckDtoToTruck(TruckDto truckDto);

    @Mapping(target = "typeId", source = "type.id")
    TruckDto truckToTruckDto(Truck truck);

    @Mapping(target = "type", source = "type.name")
    TruckGetDto truckToTruckGetDto(Truck truck);
}
