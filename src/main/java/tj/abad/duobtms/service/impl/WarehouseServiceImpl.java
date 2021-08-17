package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.dto.WarehouseDto;
import tj.abad.duobtms.mapper.WarehouseMapper;
import tj.abad.duobtms.service.WarehouseService;

import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class WarehouseServiceImpl implements WarehouseService {
    private final WarehouseRepository warehouseRepository;
    private final EntityManager entityManager;
    private final WarehouseMapper warehouseMapper;

    @Override
    public Optional<WarehouseDto> getById(Long id) {
        return warehouseRepository.findById(id).map(warehouseMapper::warehouseToWarehouseDto);
    }

    @Override
    public void deleteById(Long id) {
        warehouseRepository.deleteById(id);
    }

    @Override
    public Optional<WarehouseDto> update(Long id, WarehouseDto newWarehouse) {

        return warehouseRepository.findById(id)
                .map(oldWarehouse -> {
                    oldWarehouse.apply(warehouseMapper.warehouseDtoToWarehouse(newWarehouse));
                    return warehouseMapper.warehouseToWarehouseDto(warehouseRepository.save(oldWarehouse));
                });
    }

    @Override
    public WarehouseDto create(WarehouseDto warehouseDto) {
        var warehouse = warehouseRepository.save(warehouseMapper.warehouseDtoToWarehouse(warehouseDto));
        return warehouseMapper.warehouseToWarehouseDto(warehouse);
    }

    @Override
    public List<WarehouseDto> getAll() {
        return warehouseMapper.warehouseToWarehouseDtoList(warehouseRepository.findAll());
    }
}


