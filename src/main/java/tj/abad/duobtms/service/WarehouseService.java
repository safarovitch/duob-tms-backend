package tj.abad.duobtms.service;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.database.projection.WarehouseStateProjection;
import tj.abad.duobtms.dto.WarehouseDto;
import tj.abad.duobtms.dto.WarehouseStateResponse;
import tj.abad.duobtms.exception.ConflictToDeleteException;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface WarehouseService {
    WarehouseDto create(WarehouseDto warehouseDto) throws DuplicateKeyException;

    WarehouseDto update(Long id, WarehouseDto warehouseDto) throws DuplicateKeyException;

    Optional<WarehouseDto> getById(Long id);

    Page<WarehouseDto> getAll(GetAllRequestParams requestParams);

    void deleteById(Long id) throws ConflictToDeleteException;

    List<WarehouseDto> getAll();

    void incomeMoney(MoneyUnit moneyUnit, Warehouse warehouse, BigDecimal amount);

    void outcomeMoney(MoneyUnit moneyUnit, Warehouse warehouse, BigDecimal amount);

    void income(Warehouse warehouse, BigDecimal moneyBalanceUSD, BigDecimal secondaryAmount);

    void outcome(Warehouse warehouse, BigDecimal amount, BigDecimal secondaryAmount);

    void incomeToWarehouse(MoneyUnit moneyUnit, Warehouse warehouse, BigDecimal amount);

    void outcomeFromWarehouse(MoneyUnit moneyUnit, Warehouse warehouse, BigDecimal amount);

    Warehouse findByEmployeeId(Long employeeId);

    WarehouseStateProjection getTotalByStatusForAllWarehouses(String status);

    WarehouseStateProjection getTotalByStatusAndWarehouse(String status, Long warehouseId);

    Page<WarehouseStateResponse> getAllIncomeCargosFromWarehouseByStatus(GetAllRequestParams requestParams);

}
