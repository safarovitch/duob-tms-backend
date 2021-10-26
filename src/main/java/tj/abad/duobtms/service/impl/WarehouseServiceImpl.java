package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.MoneyUnit;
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
    public WarehouseDto update(Long id, WarehouseDto newWarehouse) throws DuplicateException {
        try {
            return warehouseMapper.warehouseToWarehouseDto(warehouseRepository.save(warehouseMapper.apply(newWarehouse, warehouseRepository.getById(id))));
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
    public Warehouse findByEmployeeId(Long employeeId) {
        return warehouseRepository.findByEmployee(employeeId);
    }

    @Override
    public List<WarehouseDto> getAll() {
        return warehouseRepository.findAll().stream().map(warehouseMapper::warehouseToWarehouseDto).collect(Collectors.toList());
    }

    public void incomeToWarehouse(MoneyUnit moneyUnit, Warehouse warehouse, BigDecimal amount) {
        switch (moneyUnit) {
            case RUB:
                warehouse.setMoneyBalanceRUB(warehouse.getMoneyBalanceRUB().add(amount));
                break;
            case TJS:
                warehouse.setMoneyBalanceTJS(warehouse.getMoneyBalanceTJS().add(amount));
                break;
            case USD:
                warehouse.setMoneyBalanceUSD(warehouse.getMoneyBalanceUSD().add(amount));
                break;
            case CNY:
                warehouse.setMoneyBalanceCNY(warehouse.getMoneyBalanceCNY().add(amount));
                break;
        }
        warehouseRepository.save(warehouse);
    }

    public void outcomeFromWarehouse(MoneyUnit moneyUnit, Warehouse warehouse, BigDecimal amount) {
        switch (moneyUnit) {
            case RUB:
                if (!checkWarehouseBalance(warehouse.getMoneyBalanceRUB(), amount)) {
                    throw new IllegalArgumentException("This " + amount + "greeter then warehouse balance");
                }
                warehouse.setMoneyBalanceRUB(warehouse.getMoneyBalanceRUB().subtract(amount));
                break;
            case TJS:
                if (!checkWarehouseBalance(warehouse.getMoneyBalanceTJS(), amount)) {
                    throw new IllegalArgumentException("This " + amount + "greeter then warehouse balance");
                }
                warehouse.setMoneyBalanceTJS(warehouse.getMoneyBalanceTJS().subtract(amount));
                break;
            case USD:
                if (!checkWarehouseBalance(warehouse.getMoneyBalanceUSD(), amount)) {
                    throw new IllegalArgumentException("This " + amount + "greeter then warehouse balance");
                }
                warehouse.setMoneyBalanceUSD(warehouse.getMoneyBalanceUSD().subtract(amount));
                break;
            case CNY:
                if (!checkWarehouseBalance(warehouse.getMoneyBalanceCNY(), amount)) {
                    throw new IllegalArgumentException("This " + amount + "greeter then warehouse balance");
                }
                warehouse.setMoneyBalanceCNY(warehouse.getMoneyBalanceCNY().subtract(amount));
                break;
        }
        warehouseRepository.save(warehouse);
    }

    private boolean checkWarehouseBalance(BigDecimal warehouseBalance, BigDecimal amount) {
        return warehouseBalance.compareTo(amount) >= 0;
    }
}


