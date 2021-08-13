package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.hibernate.Filter;
import org.hibernate.Session;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.dto.WarehouseDto;
import tj.abad.duobtms.mapper.WarehouseMapper;
import tj.abad.duobtms.service.WarehouseService;
import javax.persistence.EntityManager;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WarehouseServiceImpl implements WarehouseService {
    private final WarehouseRepository warehouseRepository;
    private final EntityManager entityManager;
    private final WarehouseMapper warehouseMapper;

    @Override
    public Optional<WarehouseDto> getById(Long id, boolean isDeleted) {
        Session session = entityManager.unwrap(Session.class);
        Filter filter = session.enableFilter("deletedWarehouseFilter");
        filter.setParameter("isDeleted", isDeleted);
        var result = warehouseRepository.findById(id).map(warehouseMapper::warehouseToWarehouseDto);
        session.disableFilter("deletedWarehouseFilter");
        return result;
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
        var temp = warehouseMapper;
        var warehouse = warehouseRepository.save(temp.warehouseDtoToWarehouse(warehouseDto));
        return warehouseMapper.warehouseToWarehouseDto(warehouse);
    }

    @Override
    public List<WarehouseDto> getAll(boolean isDeleted) {
        Session session = entityManager.unwrap(Session.class);
        Filter filter = session.enableFilter("deletedWarehouseFilter");
        filter.setParameter("isDeleted", isDeleted);
        var users = warehouseRepository.findAll();
        session.disableFilter("deletedWarehouseFilter");
        return users.stream().map(warehouseMapper::warehouseToWarehouseDto).collect(Collectors.toList());
    }
}


