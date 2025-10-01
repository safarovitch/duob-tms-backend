package tj.abad.duobtms.mapper;

import org.mapstruct.*;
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

    @Mappings({
            @Mapping(target = "unit", source = "unit"),
            @Mapping(target = "product", ignore = true),
            @Mapping(target = "totalPrice", ignore = true)
    })
    CustomCode apply(CustomCodeDto dto, @MappingTarget CustomCode customCode);
}
