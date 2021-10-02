package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tj.abad.duobtms.database.model.*;
import tj.abad.duobtms.database.repository.ApplicationRepository;
import tj.abad.duobtms.database.repository.ClientRepository;
import tj.abad.duobtms.database.repository.MoneyTransactionRepository;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.exception.EntityNotFoundException;
import tj.abad.duobtms.service.MoneyTransactionService;
import tj.abad.duobtms.utils.SessionUtils;

import java.math.BigDecimal;

@Transactional
@RequiredArgsConstructor
@Service
public class MoneyTransactionServiceImpl implements MoneyTransactionService {
    private final ApplicationRepository applicationRepository;
    private final ClientRepository clientRepository;
    private final MoneyTransactionRepository repository;
    private final WarehouseRepository warehouseRepository;

    @Override
    public void fillClientBalance(Long applicationId) {
        var application = applicationRepository.getById(applicationId);
        if (application.getStatus().equals(Status.PAID)) {
            throw new IllegalArgumentException("Application with this " + applicationId + " already accepted");
        }
        var currentUser = SessionUtils.currentEmployee();
        var warehouse = warehouseRepository.findByEmployee(currentUser.getId());
        var client = clientRepository.findById(application.getClient().getId())
                .orElseThrow(() -> new EntityNotFoundException("Entity with " + " not found"));
        if (application == null) {
            throw new EntityNotFoundException("Entity with this " + applicationId + "not found!");
        }
        var incomeTransaction = MoneyTransaction.moneyTransactionBuilder()
                .application(application)
                .moneyUnit(application.getMoneyUnit())
                .warehouse(warehouse)
                .createdBy(currentUser)
                .amount(application.getAmount())
                .currencyUSD(application.getCurrency())
                .moneyUnit(application.getMoneyUnit())
                .build();
        if (application.getApplicationType().equals(ApplicationType.INCOME_FILL_CLIENT_BALANCE)) {
            incomeTransaction.setType(TransactionType.INCOME_FILL_CLIENT_BALANCE);
            incomeToWarehouse(application.getMoneyUnit(), warehouse, application.getAmount());
            client.setBalance(BigDecimal.valueOf(client.getBalance()).add(application.getTotalUSD()).doubleValue());

        } else {
            incomeTransaction.setType(TransactionType.OUTCOME_RETURN_CLIENT_BALANCE);
            outcomeFromWarehouse(application.getMoneyUnit(), warehouse, application.getAmount());
            client.setBalance(BigDecimal.valueOf(client.getBalance()).subtract(application.getTotalUSD()).doubleValue());
        }
        application.setStatus(Status.PAID);
        applicationRepository.save(application);
        clientRepository.save(client);
        warehouseRepository.save(warehouse);
        repository.save(incomeTransaction);
    }

    @Override
    public void incomeByArticle(Long applicationId) {
        var application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new EntityNotFoundException("Entity with this" + applicationId + "not found!"));
        if (application.getStatus().equals(Status.PAID)) {
            throw new IllegalArgumentException("Application with this " + applicationId + " already accepted");
        }
        var currentUser = SessionUtils.currentEmployee();
        var employeeWarehouse = warehouseRepository.findByEmployee(currentUser.getId());
        if (application.getApplicationType().equals(ApplicationType.INCOME_BY_ARTICLE)) {
            var incomeTransaction = MoneyTransaction.moneyTransactionBuilder()
                    .application(application)
                    .warehouse(employeeWarehouse)
                    .createdBy(currentUser)
                    .moneyUnit(application.getMoneyUnit())
                    .amount(application.getAmount())
                    .moneyUnit(application.getMoneyUnit())
                    .type(TransactionType.INCOME_BY_ARTICLE)
                    .build();
            incomeToWarehouse(application.getMoneyUnit(), employeeWarehouse, application.getAmount());
            application.setStatus(Status.PAID);
            applicationRepository.save(application);
            warehouseRepository.save(employeeWarehouse);
            repository.save(incomeTransaction);
        } else {
            throw new IllegalArgumentException("Choose correct application type");
        }
    }

    @Override
    public void outcomeByArticle(Long applicationId) {
        var application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new EntityNotFoundException("Entity with this" + applicationId + "not found!"));
        if (application.getStatus().equals(Status.PAID)) {
            throw new IllegalArgumentException("Application with this " + applicationId + " already accepted");
        }
        var currentUser = SessionUtils.currentEmployee();
        var employeeWarehouse = warehouseRepository.findByEmployee(currentUser.getId());
        if (application.getApplicationType().equals(ApplicationType.OUTCOME_BY_ARTICLE)) {
            var incomeTransaction = MoneyTransaction.moneyTransactionBuilder()
                    .application(application)
                    .warehouse(employeeWarehouse)
                    .createdBy(currentUser)
                    .moneyUnit(application.getMoneyUnit())
                    .amount(application.getAmount())
                    .moneyUnit(application.getMoneyUnit())
                    .type(TransactionType.OUTCOME_BY_ARTICLE)
                    .build();
            outcomeFromWarehouse(application.getMoneyUnit(), employeeWarehouse, application.getAmount());
            application.setStatus(Status.PAID);
            applicationRepository.save(application);
            warehouseRepository.save(employeeWarehouse);
            repository.save(incomeTransaction);
        } else {
            throw new IllegalArgumentException("Choose correct application type");
        }
    }

    private void incomeToWarehouse(MoneyUnit moneyUnit, Warehouse warehouse, BigDecimal amount) {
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
    }

    private void outcomeFromWarehouse(MoneyUnit moneyUnit, Warehouse warehouse, BigDecimal amount) {
        switch (moneyUnit) {
            case RUB:
                if (!checkBalance(warehouse.getMoneyBalanceRUB(), amount)) {
                    throw new IllegalArgumentException("This " + amount + "greeter then warehouse balance");
                }
                warehouse.setMoneyBalanceRUB(warehouse.getMoneyBalanceRUB().subtract(amount));
                break;
            case TJS:
                if (!checkBalance(warehouse.getMoneyBalanceTJS(), amount)) {
                    throw new IllegalArgumentException("This " + amount + "greeter then warehouse balance");
                }
                warehouse.setMoneyBalanceTJS(warehouse.getMoneyBalanceTJS().subtract(amount));
                break;
            case USD:
                if (!checkBalance(warehouse.getMoneyBalanceUSD(), amount)) {
                    throw new IllegalArgumentException("This " + amount + "greeter then warehouse balance");
                }
                warehouse.setMoneyBalanceUSD(warehouse.getMoneyBalanceUSD().subtract(amount));
                break;
            case CNY:
                if (!checkBalance(warehouse.getMoneyBalanceCNY(), amount)) {
                    throw new IllegalArgumentException("This " + amount + "greeter then warehouse balance");
                }
                warehouse.setMoneyBalanceCNY(warehouse.getMoneyBalanceCNY().subtract(amount));
                break;
        }
    }

    private boolean checkBalance(BigDecimal warehouseBalance, BigDecimal amount) {
        return warehouseBalance.compareTo(amount) >= 0;
    }
}
