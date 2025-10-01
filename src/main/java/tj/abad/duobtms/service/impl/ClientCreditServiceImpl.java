package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.model.*;
import tj.abad.duobtms.database.projection.ClientCreditHistoryProjection;
import tj.abad.duobtms.database.projection.ClientCreditProjection;
import tj.abad.duobtms.database.repository.ClientCreditRepository;
import tj.abad.duobtms.database.repository.ClientRepository;
import tj.abad.duobtms.mapper.ClientCreditMapper;
import tj.abad.duobtms.request.ClientCreditRequest;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.ClientCreditService;
import tj.abad.duobtms.service.MoneyTransactionService;
import tj.abad.duobtms.service.WarehouseService;
import tj.abad.duobtms.utils.SessionUtils;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ClientCreditServiceImpl implements ClientCreditService {
    private final ClientCreditRepository clientCreditRepository;
    private final ClientCreditMapper clientCreditMapper;
    private final ClientRepository clientRepository;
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
                .createdBy(SessionUtils.currentEmployee())
                .parent(entity)
                .type(CreditType.PAY_DEBT).build();
        clientCreditRepository.save(newEntity);
        clientCreditRepository.save(entity);

        var client = entity.getClient();
        if(client.getCreditBalance() != null)
            client.setCreditBalance(client.getCreditBalance().subtract(request.getAmount()));
        else
            client.setCreditBalance(BigDecimal.ZERO.subtract(request.getAmount()));
        clientRepository.save(client);

        moneyTransactionService.income(
                MoneyTransaction.moneyTransactionBuilder()
                        .clientCredit(newEntity)
                        .warehouse(entity.getWarehouse())
                        .client(entity.getClient())
                        .type(TransactionType.INCOME)
                        .actualAmount(newEntity.getAmount())
                        .actualMoneyUnit(MoneyUnit.USD)
                        .convertAmount(BigDecimal.ZERO)
                        .convertMoneyUnit(entity.getWarehouse().getSecondaryMoneyUnit())
                        .build()
        );
        warehouseService.incomeMoney(MoneyUnit.USD, entity.getWarehouse(), request.getAmount());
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
        entity.setBalance(entity.getAmount());
        clientCreditRepository.save(entity);

        var client = entity.getClient();
        if(client.getCreditBalance() != null)
            client.setCreditBalance(client.getCreditBalance().add(entity.getAmount()));
        else
            client.setCreditBalance(BigDecimal.ZERO.add(entity.getAmount()));

        clientRepository.save(client);

        moneyTransactionService.outcome(
                MoneyTransaction.moneyTransactionBuilder()
                        .clientCredit(entity)
                        .warehouse(entity.getWarehouse())
                        .client(entity.getClient())
                        .type(TransactionType.OUTCOME)
                        .actualAmount(entity.getAmount())
                        .actualMoneyUnit(MoneyUnit.USD)
                        .convertAmount(BigDecimal.ZERO)
                        .convertMoneyUnit(entity.getWarehouse().getSecondaryMoneyUnit())
                        .build()
        );
        warehouseService.outcomeMoney(MoneyUnit.USD, entity.getWarehouse(), entity.getAmount());
    }

    @Override
    public Page<ClientCreditProjection> getAll(Long clientId, GetAllRequestParams requestParams) {
        if(SessionUtils.isEmployee(Objects.requireNonNull(SessionUtils.currentUser()))) {
            return clientCreditRepository.findAllByClientIdAndWarehouseId(clientId, Objects.requireNonNull(SessionUtils.currentEmployee()).getWarehouse().getId(), requestParams.page());
        }
        return clientCreditRepository.findAllByClientId(clientId, requestParams.page());
    }

    @Override
    public Page<ClientCreditProjection> getAll(GetAllRequestParams requestParams) {
        return clientCreditRepository.findAllByClientId(Objects.requireNonNull(SessionUtils.currentClient()).getId(), requestParams.page());
    }

    @Override
    public List<ClientCreditHistoryProjection> getHistoryById(Long parentId) {
        return clientCreditRepository.findAllByParentId(parentId);
    }
}
