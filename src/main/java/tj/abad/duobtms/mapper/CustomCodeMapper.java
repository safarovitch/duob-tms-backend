package tj.abad.duobtms.mapper;

import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import tj.abad.duobtms.database.model.CustomCode;
import tj.abad.duobtms.dto.CustomCodeDto;

@Mapper(componentModel = "spring", uses = ProductMapper.class, injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public interface CustomCodeMapper {

    @Mapping(target = "unit", source = "unit")
    CustomCode customCodeDtoToCustomCode(CustomCodeDto customCodeDto);

    @Mappings({
            @Mapping(target = "productDto", source = "product")
    })
    CustomCodeDto customCodeToCustomCodeDto(CustomCode customCode);


}
