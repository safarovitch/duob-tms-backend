package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import tj.abad.duobtms.database.model.CargoType;
import tj.abad.duobtms.dto.CargoTypeDto;

@Mapper(componentModel = "spring")
public interface CargoTypeMapper {

    CargoTypeDto cargoTypeToCargoTypeDto(CargoType cargoType);

    CargoType cargoTypeDtoToCargoType(CargoTypeDto cargoTypeDto);

}
