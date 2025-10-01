package tj.abad.duobtms.service;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import tj.abad.duobtms.database.projection.ClientOptionProjection;
import tj.abad.duobtms.dto.ClientDto;
import tj.abad.duobtms.exception.DuobTmsException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.response.ClientCargosProjection;
import tj.abad.duobtms.response.ClientReconciliationProjectionImpl;
import tj.abad.duobtms.response.TotalCargoResponse;

import java.math.BigDecimal;
import java.util.List;

public interface ClientService {
    ClientDto save(ClientDto dto) throws DuplicateKeyException;

    ClientDto update(ClientDto dto) throws DuplicateKeyException;

    void delete(Long clientId);

    Page<ClientDto> getAll(GetAllRequestParams requestParams);

    List<ClientOptionProjection> getAll();

    ClientDto getById(Long clientId);

    BigDecimal getBalance(Long clientId);

    Page<ClientCargosProjection> getAllIncomeCargos(GetAllRequestParams requestParams);

    Page<ClientCargosProjection> getAllIncomeCargosByClientId(Long clientId, GetAllRequestParams requestParams);

    TotalCargoResponse getTotalOfCargo(Long id, GetAllRequestParams requestParams);

    Page<ClientReconciliationProjectionImpl> getClientReconciliation(Long clientId, GetAllRequestParams requestParams) throws DuobTmsException;
}
