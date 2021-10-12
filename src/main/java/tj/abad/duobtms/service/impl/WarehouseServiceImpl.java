package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.database.model.Warehouse_;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.dto.WarehouseDto;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.mapper.WarehouseMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.WarehouseService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WarehouseServiceImpl implements WarehouseService {
    private final WarehouseRepository warehouseRepository;
    private final WarehouseMapper warehouseMapper;

    @Override
    public WarehouseDto create(WarehouseDto warehouseDto) throws DuplicateException {
        try {
            var warehouse = warehouseMapper.warehouseDtoToWarehouse(warehouseDto);
            warehouse.setFuelBalance(BigDecimal.ZERO);
            warehouse.setMoneyBalanceTJS(BigDecimal.ZERO);
            warehouse.setMoneyBalanceUSD(BigDecimal.ZERO);
            warehouse.setMoneyBalanceRUB(BigDecimal.ZERO);
            warehouse.setMoneyBalanceCNY(BigDecimal.ZERO);
            return warehouseMapper.warehouseToWarehouseDto(warehouseRepository.save(warehouse));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, null, warehouseDto.getName());
        }
    }

    @Override
    public Optional<WarehouseDto> update(Long id, WarehouseDto newWarehouse) throws DuplicateException {
        try {
            return warehouseRepository.findById(id)
                    .map(oldWarehouse -> {
                        oldWarehouse.apply(warehouseMapper.warehouseDtoToWarehouse(newWarehouse));
                        return warehouseMapper.warehouseToWarehouseDto(warehouseRepository.save(oldWarehouse));
                    });
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateException(null, null, newWarehouse.getName());
        }
    }

    @Override
    public Page<WarehouseDto> getAll(GetAllRequestParams requestParams) {
        return warehouseRepository.findAll((Specification<Warehouse>)
                (root, cq, cb) -> cb.like(cb.upper(root.get(Warehouse_.NAME)), "%" + requestParams.getSearch().toUpperCase() + "%"), requestParams.page())
                .map(warehouseMapper::warehouseToWarehouseDto);
    }

    @Override
    public Optional<WarehouseDto> getById(Long id) {
        return warehouseRepository.findById(id).map(warehouseMapper::warehouseToWarehouseDto);
    }

    @Override
    public void deleteById(Long id) throws ConflictToDeleteException {
        var warehouse = warehouseRepository.getById(id);
        if (!warehouse.getTariffs().isEmpty()) throw new ConflictToDeleteException("Склад", warehouse.getName());
        if (!warehouse.getEmployees().isEmpty()) throw new ConflictToDeleteException("Склад", warehouse.getName());
        warehouseRepository.deleteById(id);
    }

    @Override
    public List<WarehouseDto> getAll() {
        return warehouseRepository.findAll().stream().map(warehouseMapper::warehouseToWarehouseDto).collect(Collectors.toList());
    }
}


