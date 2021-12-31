package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.CargoStatus;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.database.model.Warehouse_;
import tj.abad.duobtms.database.projection.WarehouseStateProjection;
import tj.abad.duobtms.database.repository.IncomeCargoRepository;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.database.specification.WarehouseStateSpecification;
import tj.abad.duobtms.dto.WarehouseDto;
import tj.abad.duobtms.dto.WarehouseStateResponse;
import tj.abad.duobtms.exception.BalanceNotEnoughException;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.mapper.IncomeCargoMapper;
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
    private final WarehouseMapper mapper;
    private final IncomeCargoRepository incomeCargoRepository;
    private final IncomeCargoMapper incomeCargoMapper;

    @Override
    public WarehouseDto create(WarehouseDto warehouseDto) throws DuplicateKeyException {
        try {
            var warehouse = mapper.toEntity(warehouseDto);
            warehouse.setFuelBalance(BigDecimal.ZERO);
            warehouse.setMoneyBalanceTJS(BigDecimal.ZERO);
            warehouse.setMoneyBalanceUSD(BigDecimal.ZERO);
            warehouse.setMoneyBalanceRUB(BigDecimal.ZERO);
            warehouse.setMoneyBalanceCNY(BigDecimal.ZERO);
            warehouse.setSecondaryMoneyBalance(BigDecimal.ZERO);
            return mapper.toDto(warehouseRepository.save(warehouse));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(warehouseDto.getName());
        }
    }

    @Override
    public WarehouseDto update(Long id, WarehouseDto newWarehouse) throws DuplicateKeyException {
        try {
            return mapper.toDto(warehouseRepository.save(mapper.apply(newWarehouse, warehouseRepository.getById(id))));
        } catch (DataIntegrityViolationException e) {
            throw new DuplicateKeyException(newWarehouse.getName());
        }
    }

    @Override
    public Page<WarehouseDto> getAll(GetAllRequestParams requestParams) {
        return warehouseRepository.findAll((Specification<Warehouse>)
                (root, cq, cb) -> cb.like(cb.upper(root.get(Warehouse_.NAME)), "%" + requestParams.getSearch().toUpperCase() + "%"), requestParams.page())
                .map(mapper::toDto);
    }

    @Override
    public Optional<WarehouseDto> getById(Long id) {
        return warehouseRepository.findById(id).map(mapper::toDto);
    }

    @Override
    public void deleteById(Long id) throws ConflictToDeleteException {
        var warehouse = warehouseRepository.getById(id);
        if (!warehouse.getTariffs().isEmpty())
            throw new ConflictToDeleteException(warehouse.getName() + "  используется в тарифах!");
        if (!warehouse.getEmployees().isEmpty())
            throw new ConflictToDeleteException(warehouse.getName() + "  имеет сотрудники!");
        warehouseRepository.deleteById(id);
    }

    @Override
    public Warehouse findByEmployeeId(Long employeeId) {
        return warehouseRepository.findByEmployee(employeeId);
    }

    @Override
    public List<WarehouseDto> getAll() {
        return warehouseRepository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    @Override
    public void incomeMoney(MoneyUnit moneyUnit, Warehouse warehouse, BigDecimal amount) {
        if (moneyUnit == MoneyUnit.USD) {
            warehouse.setMoneyBalanceUSD(warehouse.getMoneyBalanceUSD().add(amount));
        } else {
            warehouse.setSecondaryMoneyBalance(warehouse.getSecondaryMoneyBalance().add(amount));
        }
        warehouseRepository.save(warehouse);
    }

    @Override
    public void outcomeMoney(MoneyUnit moneyUnit, Warehouse warehouse, BigDecimal amount) {
        if (moneyUnit == MoneyUnit.USD) {
            checkWarehouseBalance(warehouse.getMoneyBalanceUSD(), amount);
            warehouse.setMoneyBalanceUSD(warehouse.getMoneyBalanceUSD().subtract(amount));
        } else {
            checkWarehouseBalance(warehouse.getSecondaryMoneyBalance(), amount);
            warehouse.setSecondaryMoneyBalance(warehouse.getSecondaryMoneyBalance().subtract(amount));
        }
        warehouseRepository.save(warehouse);
    }

    @Override
    public void income(Warehouse warehouse, BigDecimal amount, BigDecimal secondaryAmount) {
        warehouse.setMoneyBalanceUSD(warehouse.getMoneyBalanceUSD().add(amount));
        warehouse.setSecondaryMoneyBalance(warehouse.getSecondaryMoneyBalance().add(secondaryAmount));
        warehouseRepository.save(warehouse);
    }

    @Override
    public void outcome(Warehouse warehouse, BigDecimal amount, BigDecimal secondaryAmount) {
        checkWarehouseBalance(warehouse.getMoneyBalanceUSD(), amount);
        checkWarehouseBalance(warehouse.getSecondaryMoneyBalance(), secondaryAmount);
        warehouse.setMoneyBalanceUSD(warehouse.getMoneyBalanceUSD().subtract(amount));
        warehouse.setSecondaryMoneyBalance(warehouse.getSecondaryMoneyBalance().subtract(secondaryAmount));
        warehouseRepository.save(warehouse);
    }

    @Override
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

    @Override
    public void outcomeFromWarehouse(MoneyUnit moneyUnit, Warehouse warehouse, BigDecimal amount) {
        switch (moneyUnit) {
            case RUB:
                checkWarehouseBalance(warehouse.getMoneyBalanceCNY(), amount);
                warehouse.setMoneyBalanceRUB(warehouse.getMoneyBalanceRUB().subtract(amount));
                break;
            case TJS:
                checkWarehouseBalance(warehouse.getMoneyBalanceCNY(), amount);
                warehouse.setMoneyBalanceTJS(warehouse.getMoneyBalanceTJS().subtract(amount));
                break;
            case USD:
                checkWarehouseBalance(warehouse.getMoneyBalanceCNY(), amount);
                warehouse.setMoneyBalanceUSD(warehouse.getMoneyBalanceUSD().subtract(amount));
                break;
            case CNY:
                checkWarehouseBalance(warehouse.getMoneyBalanceCNY(), amount);
                warehouse.setMoneyBalanceCNY(warehouse.getMoneyBalanceCNY().subtract(amount));
                break;
        }
        warehouseRepository.save(warehouse);
    }

    private void checkWarehouseBalance(BigDecimal warehouseBalance, BigDecimal amount) {
        if (warehouseBalance.compareTo(amount) < 0)
            throw new BalanceNotEnoughException(amount + "больше чем остаток в складе");
    }

    @Override
    public WarehouseStateProjection getTotalByStatusForAllWarehouses(String status) {
        return incomeCargoRepository.getTotalByStatusForAllWarehouses(status);
    }

    @Override
    public WarehouseStateProjection getTotalByStatusAndWarehouse(String status, Long warehouseId) {
        return incomeCargoRepository.getTotalByStatusAndWarehouse(status, warehouseId);
    }

    @Override
    public Page<WarehouseStateResponse> getAllIncomeCargosFromWarehouseByStatus(GetAllRequestParams requestParams) {
        var cargos = incomeCargoRepository.findAll(WarehouseStateSpecification.findByRequestParams(requestParams), requestParams.page());
        var incDto = cargos.map(incomeCargoMapper::incomeCargoOfWarehouse);
        var result = incDto.map(entity -> {
            var cargoTemps = entity.getCargos().stream().filter(e -> e.getStatus() == CargoStatus.valueOf((String) requestParams.getExtraParams().get("status"))).collect(Collectors.toList());
            entity.setCargos(cargoTemps);
            return entity;
        });
        return result;
    }
}


