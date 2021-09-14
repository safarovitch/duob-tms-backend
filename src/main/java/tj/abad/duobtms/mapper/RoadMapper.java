package tj.abad.duobtms.mapper;

import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import org.springframework.beans.factory.annotation.Autowired;
import tj.abad.duobtms.database.model.Road;
import tj.abad.duobtms.database.repository.DriverRepository;
import tj.abad.duobtms.database.repository.TrailerRepository;
import tj.abad.duobtms.database.repository.TruckRepository;
import tj.abad.duobtms.dto.RoadDto;

@Mapper(componentModel = "spring",
        uses = {
                DriverRepository.class,
                TruckRepository.class,
                TrailerRepository.class
        },
        injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public abstract class RoadMapper {
    @Autowired
    protected DriverRepository driverRepository;
    @Autowired
    protected TruckRepository truckRepository;
    @Autowired
    protected TrailerRepository trailerRepository;

    @Mappings({@Mapping(target = "driver", expression = "java(driverRepository.findById(source.getDriverId()).orElseThrow(() " +
            "-> new tj.abad.duobtms.exception.EntityNotFoundException(\"Entity with \" + source.getDriverId() + \"not found\")))"),
            @Mapping(target = "truck", expression = "java(truckRepository.findById(source.getTruckId()).orElseThrow(() " +
                    "-> new tj.abad.duobtms.exception.EntityNotFoundException(\"Entity with \" + source.getTruckId() + \"not found\")))"),
            @Mapping(target = "trailer", expression = "java(trailerRepository.findById(source.getTrailerId()).orElseThrow(() " +
                    "-> new tj.abad.duobtms.exception.EntityNotFoundException(\"Entity with \" + source.getTrailerId() + \"not found\")))")})
    public abstract Road roadDtoToRoad(RoadDto source);

    public abstract RoadDto roadToRoadDto(Road road);

    @Mapping(ignore = true, target = "truck")
    @Mapping(ignore = true, target = "trailer")
    @Mapping(ignore = true, target = "driver")
    @Mapping(ignore = true, target = "departureDate")
    @Mapping(ignore = true, target = "arrivalDate")
    public abstract Road apply(RoadDto roadDto);
}