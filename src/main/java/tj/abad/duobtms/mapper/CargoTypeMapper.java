package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import tj.abad.duobtms.database.model.CargoType;
import tj.abad.duobtms.dto.CargoTypeDto;

@Mapper(componentModel = "spring")
public interface CargoTypeMapper {

    CargoTypeDto toDto(CargoType cargoType);

    CargoType toEntity(CargoTypeDto cargoTypeDto);

    CargoType apply(CargoTypeDto dto, @MappingTarget CargoType cargoType);

}
