package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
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

import javax.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WarehouseServiceImpl implements WarehouseService {
    private final WarehouseRepository repository;
    private final WarehouseMapper mapper;
    private final IncomeCargoRepository incomeCargoRepository;
    private final IncomeCargoMapper incomeCargoMapper;

    @Override
    public WarehouseDto create(WarehouseDto dto) throws DuplicateKeyException {
        var exist = repository.findFirstByName(dto.getName());
        if (exist == null) {
            var warehouse = mapper.toEntity(dto);
            warehouse.setFuelBalance(BigDecimal.ZERO);
            warehouse.setMoneyBalanceUSD(BigDecimal.ZERO);
            warehouse.setSecondaryMoneyBalance(BigDecimal.ZERO);
            return mapper.toDto(repository.save(warehouse));
        } else {
            throw new DuplicateKeyException(dto.getName());
        }
    }

    @Override
    public WarehouseDto update(Long id, WarehouseDto dto) throws DuplicateKeyException {
        var oW = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Склад с такой идентификатор  " + dto.getId() + " не существует"));
        var exist = repository.findFirstByName(dto.getName());
        if (Objects.equals(oW.getId(), exist.getId()) || exist == null) {
            var updated = mapper.apply(dto, oW);
            return mapper.toDto(repository.save(updated));
        } else {
            throw new DuplicateKeyException(dto.getName());
        }
    }

    @Override
    public Page<WarehouseDto> getAll(GetAllRequestParams requestParams) {
        return repository.findAll((Specification<Warehouse>)
                (root, cq, cb) -> cb.like(cb.upper(root.get(Warehouse_.NAME)), "%" + requestParams.getSearch().toUpperCase() + "%"), requestParams.page())
                .map(mapper::toDto);
    }

    @Override
    public Optional<WarehouseDto> getById(Long id) {
        return repository.findById(id).map(mapper::toDto);
    }

    @Override
    public void deleteById(Long id) throws ConflictToDeleteException {
        var warehouse = repository.getById(id);
        if (!warehouse.getTariffs().isEmpty())
            throw new ConflictToDeleteException(warehouse.getName() + "  используется в тарифах!");
        if (!warehouse.getEmployees().isEmpty())
            throw new ConflictToDeleteException(warehouse.getName() + "  имеет сотрудники!");
        repository.deleteById(id);
    }

    @Override
    public Warehouse findByEmployeeId(Long employeeId) {
        return repository.findByEmployee(employeeId);
    }

    @Override
    public List<WarehouseDto> getAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    @Override
    public void incomeMoney(MoneyUnit moneyUnit, Warehouse warehouse, BigDecimal amount) {
        if (moneyUnit == MoneyUnit.USD) {
            warehouse.setMoneyBalanceUSD(warehouse.getMoneyBalanceUSD().add(amount));
        } else {
            warehouse.setSecondaryMoneyBalance(warehouse.getSecondaryMoneyBalance().add(amount));
        }
        repository.save(warehouse);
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
        repository.save(warehouse);
    }

    @Override
    public void income(Warehouse warehouse, BigDecimal amount, BigDecimal secondaryAmount) {
        warehouse.setMoneyBalanceUSD(warehouse.getMoneyBalanceUSD().add(amount));
        warehouse.setSecondaryMoneyBalance(warehouse.getSecondaryMoneyBalance().add(secondaryAmount));
        repository.save(warehouse);
    }

    @Override
    public void outcome(Warehouse warehouse, BigDecimal amount, BigDecimal secondaryAmount) {
        checkWarehouseBalance(warehouse.getMoneyBalanceUSD(), amount);
        checkWarehouseBalance(warehouse.getSecondaryMoneyBalance(), secondaryAmount);
        warehouse.setMoneyBalanceUSD(warehouse.getMoneyBalanceUSD().subtract(amount));
        warehouse.setSecondaryMoneyBalance(warehouse.getSecondaryMoneyBalance().subtract(secondaryAmount));
        repository.save(warehouse);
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
        incDto.getContent().forEach(e -> {
            e.setTotalVolume(round(e.getTotalVolume(), 3));
        });
        return incDto.map(entity -> {
            var cargoTemps = entity.getCargos().stream().filter(e -> e.getStatus() == CargoStatus.valueOf((String) requestParams.getExtraParams().get("status"))).collect(Collectors.toList());
            entity.setCargos(cargoTemps);
            return entity;
        });
    }

    public static double round(double value, int places) {
        if (places < 0) throw new IllegalArgumentException();

        BigDecimal bd = BigDecimal.valueOf(value);
        bd = bd.setScale(places, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }
}


