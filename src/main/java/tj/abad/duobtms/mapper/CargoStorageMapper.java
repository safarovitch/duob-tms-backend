package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import tj.abad.duobtms.database.model.CargoStorage;
import tj.abad.duobtms.dto.CargoStorageDto;

@Mapper(componentModel = "spring")
public interface CargoStorageMapper {

    CargoStorage storageDtoToStorage(CargoStorageDto cargoStorageDto);

    CargoStorageDto storageToStorageDto(CargoStorage cargoStorage);
}
