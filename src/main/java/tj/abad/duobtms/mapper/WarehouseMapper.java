package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.dto.WarehouseDto;

@Mapper(componentModel = "spring")
public interface WarehouseMapper {

    WarehouseDto warehouseToWarehouseDto(Warehouse warehouse);

    Warehouse warehouseDtoToWarehouse(WarehouseDto warehouseDto);

    @Mapping(ignore = true, target = "moneyBalanceTJS")
    @Mapping(ignore = true, target = "moneyBalanceUSD")
    @Mapping(ignore = true, target = "moneyBalanceRUB")
    @Mapping(ignore = true, target = "moneyBalanceCNY")
    @Mapping(ignore = true, target = "fuelBalance")
    Warehouse apply(WarehouseDto warehouseDto, @MappingTarget Warehouse warehouse);
}
