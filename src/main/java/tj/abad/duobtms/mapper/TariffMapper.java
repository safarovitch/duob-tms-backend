package tj.abad.duobtms.mapper;

import org.mapstruct.InjectionStrategy;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Mappings;
import tj.abad.duobtms.database.model.Tariff;
import tj.abad.duobtms.dto.TariffDto;

@Mapper(componentModel = "spring", uses = {WarehouseMapper.class, CargoTypeMapper.class},
        injectionStrategy = InjectionStrategy.CONSTRUCTOR)
public interface TariffMapper {
    @Mappings({
            @Mapping(target = "warehouseDto", source = "warehouse"),
            @Mapping(target = "cargoTypeDto", source = "cargoType")
    })
    TariffDto tariffToTariffDto(Tariff tariff);

    Tariff tariffDtoToTariff(TariffDto tariffDto);
}
