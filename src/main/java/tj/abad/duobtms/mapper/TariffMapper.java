package tj.abad.duobtms.mapper;

import org.mapstruct.*;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.database.model.Tariff;
import tj.abad.duobtms.dto.TariffDto;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Mapper(componentModel = "spring", uses = {WarehouseMapper.class, CargoTypeMapper.class, TariffMapper.class},
        injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public interface TariffMapper {

    @Mappings({
            @Mapping(target = "warehouseDto", source = "warehouse"),
            @Mapping(target = "updatedDate", expression = "java(toDate(source.getUpdatedDate()))"),
            @Mapping(target = "createdDate", expression = "java(toDate(source.getCreatedDate()))"),
            @Mapping(target = "updatedBy", expression = "java(updatedBy(source.getUpdatedBy()))")
    })
    TariffDto toDto(Tariff source);

    @Mappings({
            @Mapping(ignore = true, target = "createdDate"),
            @Mapping(ignore = true, target = "updatedDate"),
            @Mapping(ignore = true, target = "updatedBy")
    })
    Tariff toEntity(TariffDto tariffDto);

    @Mappings({
            @Mapping(ignore = true, target = "createdDate"),
            @Mapping(ignore = true, target = "updatedDate"),
            @Mapping(ignore = true, target = "updatedBy")
    })
    Tariff apply(TariffDto source, @MappingTarget Tariff target);

    default LocalDate toDate(LocalDateTime dateTime) {
        return dateTime.toLocalDate();
    }

    default String updatedBy(Employee employee) {
        return employee != null ? employee.getName() : null;
    }

}
