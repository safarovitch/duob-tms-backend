package tj.abad.duobtms.service;

import org.springframework.data.domain.Page;
import tj.abad.duobtms.database.model.ExchangeTransaction;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.dto.ExchangeDto;
import tj.abad.duobtms.request.ExchangeTransactionRequest;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.ExchangeTransactionResponse;

import java.math.BigDecimal;
import java.util.List;

public interface ExchangeService {

    Double getCurrency(MoneyUnit unit);

    ExchangeDto save(ExchangeDto dto);

    ExchangeDto update(ExchangeDto dto);

    void delete(Long exchangeId);

    List<ExchangeDto> getAll();

    ExchangeTransactionResponse createTransaction(ExchangeTransactionRequest request);

    Page<ExchangeTransactionResponse> getAllTransactions(GetAllRequestParams requestParams, Long employeeId);

}
