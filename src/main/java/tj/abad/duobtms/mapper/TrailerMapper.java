package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import tj.abad.duobtms.database.model.Trailer;
import tj.abad.duobtms.database.model.Truck;
import tj.abad.duobtms.dto.TrailerDto;

@Mapper(componentModel = "spring", uses = {Truck.class})
public interface TrailerMapper {
    @Mappings({
            @Mapping(target = "truckId", source = "truck.id"),
            @Mapping(target = "truckNumber", source = "truck.number")
    })
    TrailerDto trailerToTrailerDto(Trailer trailer);

//    @Mapping(target = "truck", ignore = true)
    Trailer trailerDtoToTrailer(TrailerDto trailerDto);
}
