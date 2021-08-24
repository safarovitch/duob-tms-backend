package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.dto.WarehouseDto;

@Mapper(componentModel = "spring")
public interface WarehouseMapper {

    WarehouseDto warehouseToWarehouseDto(Warehouse warehouse);

    Warehouse warehouseDtoToWarehouse(WarehouseDto warehouseDto);
}
