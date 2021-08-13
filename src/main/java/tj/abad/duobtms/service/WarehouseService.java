package tj.abad.duobtms.service;

import tj.abad.duobtms.dto.WarehouseDto;

import java.util.List;
import java.util.Optional;

public interface WarehouseService {
    Optional<WarehouseDto> getById(Long id,boolean isDeleted);

    void deleteById(Long id);

    Optional<WarehouseDto> update(Long id, WarehouseDto warehouseDto);

    WarehouseDto create(WarehouseDto warehouseDto);

    List<WarehouseDto> getAll(boolean isDeleted);
}
