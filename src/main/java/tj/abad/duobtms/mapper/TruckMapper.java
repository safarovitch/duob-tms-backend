package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import tj.abad.duobtms.database.model.Truck;
import tj.abad.duobtms.dto.TruckDto;
import tj.abad.duobtms.dto.TruckGetDto;

@Mapper(componentModel = "spring")

public interface TruckMapper {

    Truck truckDtoToTruck(TruckDto truckDto);

    TruckDto truckToTruckDto(Truck truck);

    TruckGetDto truckToTruckGetDto(Truck truck);
}
