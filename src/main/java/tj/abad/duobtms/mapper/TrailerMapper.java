package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import tj.abad.duobtms.database.model.Trailer;
import tj.abad.duobtms.dto.TrailerDto;

@Mapper(componentModel = "spring")
public interface TrailerMapper {

    TrailerDto trailerToTrailerDto(Trailer trailer);

    Trailer trailerDtoToTrailer(TrailerDto trailerDto);
}
