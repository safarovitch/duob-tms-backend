package tj.abad.duobtms.mapper;

import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.springframework.beans.factory.annotation.Autowired;
import tj.abad.duobtms.database.model.Fuel;
import tj.abad.duobtms.database.repository.RoadRepository;
import tj.abad.duobtms.dto.FuelDto;

@Mapper(componentModel = "spring",
        uses = {
                RoadRepository.class
        },
        injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public abstract class FuelMapper {
    @Autowired
    protected RoadRepository roadRepository;

    @Mapping(target = "road", expression = "java(roadRepository.findById(source.getRoadId()).orElseThrow(() " +
            "-> new tj.abad.duobtms.exception.EntityNotFoundException(\"Entity with \" + source.getRoadId() + \"not found\")))")
    public abstract Fuel fuelDtoToFuel(FuelDto source);

    public abstract FuelDto fuelToFuelDto(Fuel fuel);

    @Mapping(ignore = true, target = "road")
    public abstract Fuel apply(FuelDto fuelDto, @MappingTarget Fuel fuel);
}
