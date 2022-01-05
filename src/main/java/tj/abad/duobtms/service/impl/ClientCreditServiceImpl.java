package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.*;
import tj.abad.duobtms.database.projection.ClientCreditHistoryProjection;
import tj.abad.duobtms.database.projection.ClientCreditProjection;
import tj.abad.duobtms.database.repository.ClientCreditRepository;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.mapper.ClientCreditMapper;
import tj.abad.duobtms.request.ClientCreditRequest;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.ClientCreditService;
import tj.abad.duobtms.service.MoneyTransactionService;
import tj.abad.duobtms.service.WarehouseService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ClientCreditServiceImpl implements ClientCreditService {
    private final ClientCreditRepository clientCreditRepository;
    private final ClientCreditMapper clientCreditMapper;
    private final WarehouseRepository warehouseRepository;
    private final WarehouseService warehouseService;
    private final MoneyTransactionService moneyTransactionService;

    @Override
    public ClientCreditProjection create(ClientCreditRequest request) {
        var entity = clientCreditMapper.toEntity(request);
        entity.setType(CreditType.BORROW);
        clientCreditRepository.save(entity);
        return clientCreditRepository.getOneById(entity.getId());
    }

    @Override
    public ClientCreditProjection update(ClientCreditRequest request) {
        return null;
    }

    @Override
    public void debtRepayment(ClientCreditRequest request) {
        var entity = clientCreditRepository.getById(request.getParentId());
        entity.setBalance(entity.getBalance().subtract(request.getAmount()));
        var newEntity = ClientCredit.clientCreditBuilder()
                .amount(request.getAmount())
                .parent(entity)
                .type(CreditType.PAY_DEBT).build();

        warehouseService.incomeToWarehouse(MoneyUnit.USD, entity.getWarehouse(), request.getAmount());
        clientCreditRepository.save(newEntity);
    }

    @Override
    public void delete(Long clientCreditId) {
        clientCreditRepository.deleteById(clientCreditId);
    }

    @Override
    public void adminApproval(Long clientCreditId) {
        var entity = clientCreditRepository.getById(clientCreditId);
        entity.setAdminApproval(true);
        clientCreditRepository.save(entity);
    }

    @Override
    public void cashierApproval(Long clientCreditId) {
        var entity = clientCreditRepository.getById(clientCreditId);
        entity.setCashierApproval(true);
        warehouseService.outcomeFromWarehouse(MoneyUnit.USD, entity.getWarehouse(), entity.getAmount());
        entity.setBalance(entity.getAmount());
        clientCreditRepository.save(entity);
    }

    @Override
    public Page<ClientCreditProjection> getAll(Long clientId, GetAllRequestParams requestParams) {
        return clientCreditRepository.findAllByClientId(clientId, requestParams.page());
    }

    @Override
    public List<ClientCreditHistoryProjection> getHistoryById(Long parentId) {
        return clientCreditRepository.findAllByParentId(parentId);
    }
}
