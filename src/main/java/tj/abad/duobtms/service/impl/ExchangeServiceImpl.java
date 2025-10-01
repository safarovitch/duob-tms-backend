package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tj.abad.duobtms.database.model.MoneyTransaction;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.TransactionType;
import tj.abad.duobtms.database.repository.ExchangeRepository;
import tj.abad.duobtms.database.repository.ExchangeTransactionRepository;
import tj.abad.duobtms.database.specification.ExchangeTransactionSpecification;
import tj.abad.duobtms.dto.ExchangeDto;
import tj.abad.duobtms.mapper.ExchangeMapper;
import tj.abad.duobtms.request.ExchangeTransactionRequest;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.ExchangeTransactionResponse;
import tj.abad.duobtms.service.ExchangeService;
import tj.abad.duobtms.service.WarehouseService;
import tj.abad.duobtms.utils.SessionUtils;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ExchangeServiceImpl implements ExchangeService {
    private final ExchangeRepository exchangeRepository;
    private final ExchangeTransactionRepository exchangeTransactionRepository;
    private final WarehouseService warehouseService;
    private final ExchangeMapper exchangeMapper;

    @Override
    public ExchangeDto save(ExchangeDto dto) {
        var exchange = exchangeRepository.getByUnit(dto.getUnit());
        if (exchange != null) {
            dto.setId(exchange.getId());
            return exchangeMapper.fromExchangeToExchangeDto(exchangeRepository.save(exchangeMapper.apply(dto, exchange)));
        } else {
            return exchangeMapper.fromExchangeToExchangeDto(exchangeRepository.save(exchangeMapper.fromExchangeDtoToExchange(dto)));
        }
    }

    @Override
    public ExchangeDto update(ExchangeDto dto) {
        return exchangeMapper.fromExchangeToExchangeDto(exchangeRepository.save(exchangeMapper.apply(dto, exchangeRepository.getById(dto.getId()))));
    }

    @Override
    public void delete(Long exchangeId) {
        exchangeRepository.deleteById(exchangeId);
    }

    @Override
    public List<ExchangeDto> getAll() {
        return exchangeRepository.findAll().stream().map(exchangeMapper::fromExchangeToExchangeDto).collect(Collectors.toList());
    }

    @Override
    public Double getCurrency(MoneyUnit unit) {
        var entity = exchangeRepository.getByUnit(unit);
        if (entity != null) {
            return exchangeRepository.getByUnit(unit).getCurrency();
        }
        return null;
    }

    @Override
    @Transactional
    public ExchangeTransactionResponse createTransaction(ExchangeTransactionRequest request) {
        var currentUser = SessionUtils.currentEmployee();
        var warehouse = warehouseService.findByEmployeeId(currentUser.getId());
        var entity = exchangeMapper.toEntity(request);
        entity.setCreatedDate(LocalDateTime.now());
        entity.setWarehouse(warehouse);
        entity.setCreatedBy(currentUser);
        warehouseService.outcomeMoney(entity.getActualMoneyUnit(), warehouse, entity.getActualAmount());
        warehouseService.incomeMoney(entity.getConvertMoneyUnit(), warehouse, entity.getConvertAmount());

        var currency = BigDecimal.valueOf(getCurrency(warehouse.getSecondaryMoneyUnit())).setScale(3, RoundingMode.HALF_EVEN);
        var incomeTransaction = MoneyTransaction.moneyTransactionBuilder()
                .type(TransactionType.INCOME)
                .currency(currency)
                .createdBy(currentUser)
                .warehouse(warehouse)
                .build();
        var outcomeTransaction = MoneyTransaction.moneyTransactionBuilder()
                .type(TransactionType.OUTCOME)
                .currency(currency)
                .createdBy(currentUser)
                .warehouse(warehouse)
                .build();
        if (entity.getActualMoneyUnit().equals(MoneyUnit.USD)) {
            outcomeTransaction.setActualAmount(entity.getActualAmount());
            outcomeTransaction.setActualMoneyUnit(entity.getActualMoneyUnit());
            outcomeTransaction.setConvertAmount(BigDecimal.ZERO);
            outcomeTransaction.setConvertMoneyUnit(warehouse.getSecondaryMoneyUnit());
            outcomeTransaction.setTotalAmount(entity.getActualAmount());

            incomeTransaction.setActualAmount(BigDecimal.ZERO);
            incomeTransaction.setActualMoneyUnit(MoneyUnit.USD);
            incomeTransaction.setConvertAmount(request.getActualAmount());
            incomeTransaction.setConvertMoneyUnit(entity.getActualMoneyUnit());
            incomeTransaction.setTotalAmount(request.getActualAmount().divide(currency, RoundingMode.HALF_EVEN));
        } else {
            outcomeTransaction.setActualAmount(BigDecimal.ZERO);
            outcomeTransaction.setActualMoneyUnit(MoneyUnit.USD);
            outcomeTransaction.setConvertAmount(request.getActualAmount());
            outcomeTransaction.setConvertMoneyUnit(entity.getActualMoneyUnit());
            outcomeTransaction.setTotalAmount(request.getActualAmount().divide(currency, RoundingMode.HALF_EVEN));

            incomeTransaction.setActualAmount(entity.getConvertAmount());
            incomeTransaction.setActualMoneyUnit(entity.getConvertMoneyUnit());
            incomeTransaction.setConvertAmount(BigDecimal.ZERO);
            incomeTransaction.setConvertMoneyUnit(warehouse.getSecondaryMoneyUnit());
            incomeTransaction.setTotalAmount(entity.getConvertAmount());
        }

        entity.addMoneyTransaction(outcomeTransaction);
        entity.addMoneyTransaction(incomeTransaction);

        return exchangeMapper.toResponse(exchangeTransactionRepository.save(entity));
    }

    @Override
    public Page<ExchangeTransactionResponse> getAllTransactions(GetAllRequestParams requestParams, Long employeeId) {
        return exchangeTransactionRepository.findAll(ExchangeTransactionSpecification.filter(requestParams, employeeId), requestParams.page())
                .map(exchangeMapper::toResponse);
    }
}
