package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import tj.abad.duobtms.database.model.Driver;
import tj.abad.duobtms.dto.DriverDto;

@Mapper(componentModel = "spring")
public interface DriverMapper {

    Driver driverDtoToDriver(DriverDto driverDto);

    DriverDto driverToDriverDto(Driver driver);
}
