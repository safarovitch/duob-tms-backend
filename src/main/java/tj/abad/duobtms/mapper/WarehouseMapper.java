package tj.abad.duobtms.mapper;

import org.mapstruct.Mapper;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.dto.WarehouseDto;

import java.util.List;

@Mapper(componentModel = "spring")
public interface WarehouseMapper {
    List<WarehouseDto> warehouseToWarehouseDtoList(List<Warehouse> warehouse);

    WarehouseDto warehouseToWarehouseDto(Warehouse warehouse);

    List<Warehouse> warehouseDtoToWarehouseList(List<WarehouseDto> warehouseDto);

    Warehouse warehouseDtoToWarehouse(WarehouseDto warehouseDto);
}
