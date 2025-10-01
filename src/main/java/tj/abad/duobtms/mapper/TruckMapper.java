package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Mappings;
import org.springframework.beans.factory.annotation.Autowired;
import tj.abad.duobtms.database.model.Driver;
import tj.abad.duobtms.database.model.Trailer;
import tj.abad.duobtms.database.model.Truck;
import tj.abad.duobtms.database.repository.DriverRepository;
import tj.abad.duobtms.database.repository.TrailerRepository;
import tj.abad.duobtms.database.repository.TruckTypeRepository;
import tj.abad.duobtms.dto.TruckDto;
import tj.abad.duobtms.response.TruckResponse;

@Mapper(componentModel = "spring")
public abstract class TruckMapper {

    @Autowired
    protected TruckTypeRepository truckTypeRepository;
    @Autowired
    protected TrailerRepository trailerRepository;
    @Autowired
    protected DriverRepository driverRepository;

    @Mappings({
            @Mapping(target = "type", expression = "java((truckDto.getTypeId()==null) ? null : truckTypeRepository.getById(truckDto.getTypeId()) )"),
            @Mapping(target = "driver", expression = "java((truckDto.getDriverId()==null) ? null : driverRepository.getById(truckDto.getDriverId()))"),
            @Mapping(target = "trailer", expression = "java((truckDto.getTrailerId()==null) ? null : trailerRepository.getById(truckDto.getTrailerId()))"),
            @Mapping(target = "residueOfTank", ignore = true),
    })
    public abstract Truck toTruckEntity(TruckDto truckDto);

    @Mappings({
            @Mapping(target = "typeId", source = "type.id"),
            @Mapping(target = "trailerId", source = "trailer.id"),
            @Mapping(target = "driverId", source = "driver.id"),
    })
    public abstract TruckDto toTruckDto(Truck truck);

    public abstract TruckResponse toTruckResponse(Truck truck);

    @Mappings({
            @Mapping(target = "type", expression = "java((source.getTypeId()==null) ? null : truckTypeRepository.getById(source.getTypeId()))"),
            @Mapping(target = "driver", expression = "java((source.getDriverId()==null) ? null : driverRepository.getById(source.getDriverId()))"),
            @Mapping(target = "trailer", expression = "java((source.getTrailerId()==null) ? null : trailerRepository.getById(source.getTrailerId()))"),
            @Mapping(target = "createdDate", ignore = true),
            @Mapping(target = "residueOfTank", ignore = true),
    })
    public abstract Truck applyTruck(TruckDto source, @MappingTarget Truck target);

    public abstract Trailer applyTrailer(Trailer source, @MappingTarget Trailer target);

    public abstract Driver applyTrailer(Driver source, @MappingTarget Driver target);

   /* protected TruckType getTruckType(Long id) {
        var type = truckTypeRepository.getById(id);
        return type;
    }

    protected Driver getDriver(Long id) {
        var type = driverRepository.getById(id);
        return type;
    }

    protected Trailer getTrailer(Long id) {
        var type = trailerRepository.getById(id);
        return type;
    }*/


}
