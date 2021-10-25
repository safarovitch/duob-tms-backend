package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tj.abad.duobtms.database.model.MoneyTransaction;
import tj.abad.duobtms.database.model.MoneyUnit;
import tj.abad.duobtms.database.model.TransactionType;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.database.model.application.Application;
import tj.abad.duobtms.database.model.application.ApplicationMoneyTransfer;
import tj.abad.duobtms.database.model.application.ApplicationStatus;
import tj.abad.duobtms.database.model.application.ApplicationType;
import tj.abad.duobtms.database.repository.ClientRepository;
import tj.abad.duobtms.database.repository.EmployeeRepository;
import tj.abad.duobtms.database.repository.MoneyTransactionRepository;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.database.repository.application.ApplicationArticleRepository;
import tj.abad.duobtms.database.repository.application.ApplicationClientBalanceRepository;
import tj.abad.duobtms.database.repository.application.ApplicationMoneyTransferRepository;
import tj.abad.duobtms.mapper.ApplicationMapper;
import tj.abad.duobtms.response.ApplicationClientBalanceResponse;
import tj.abad.duobtms.response.ApplicationMoneyTransferResponse;
import tj.abad.duobtms.response.application.ApplicationResponse;
import tj.abad.duobtms.service.MoneyTransactionService;
import tj.abad.duobtms.utils.SessionUtils;

import javax.persistence.EntityNotFoundException;
import java.math.BigDecimal;

@Transactional
@RequiredArgsConstructor
@Service
public class MoneyTransactionServiceImpl implements MoneyTransactionService {
    private final MoneyTransactionRepository repository;
    private final ApplicationClientBalanceRepository aCBRepository;
    private final ApplicationArticleRepository aARepository;
    private final ApplicationMoneyTransferRepository aMTRepository;
    private final ClientRepository clientRepository;
    private final WarehouseRepository warehouseRepository;
    private final EmployeeRepository employeeRepository;
    private final ApplicationMapper applicationMapper;

    @Override
    public ApplicationClientBalanceResponse transactionClientBalance(Long applicationId) {
        var application = aCBRepository.findById(applicationId)
                .orElseThrow(() -> new EntityNotFoundException("Application with id=" + applicationId + " does not exist"));
        checkRepeatAttempt(application.getStatus(), applicationId);
        var currentUser = SessionUtils.currentEmployee();
        var warehouse = warehouseRepository.findByEmployee(currentUser.getId());
        var client = clientRepository.findById(application.getClient().getId())
                .orElseThrow(() -> new EntityNotFoundException("Client with id=" + applicationId + " does not exist"));
        var cbTransaction = initTransaction(application)
                .warehouse(warehouse)
                .createdBy(currentUser)
                .build();

        if (application.getType().equals(ApplicationType.INCOME)) {
            cbTransaction.setType(TransactionType.INCOME);
            incomeToWarehouse(application.getActualMoneyUnit(), warehouse, application.getActualAmount());
            var convertedAmount = BigDecimal.ZERO;
            if (application.isConvert()) {
                convertedAmount = application.getConvertAmount();
            } else {
                convertedAmount = application.getActualAmount();
            }
            client.setBalance(BigDecimal.valueOf(client.getBalance()).add(convertedAmount).doubleValue());

        } else {
            cbTransaction.setType(TransactionType.OUTCOME);
            outcomeFromWarehouse(application.getActualMoneyUnit(), warehouse, application.getActualAmount());

            var convertedAmount = BigDecimal.ZERO;
            if (application.isConvert()) {

                convertedAmount = application.getConvertAmount();
            } else {
                convertedAmount = application.getActualAmount();
            }
            if (application.getConvertAmount().compareTo(BigDecimal.valueOf(client.getBalance()))>0) {
                throw new IllegalArgumentException("Your balance not enough for returning");
            }
            client.setBalance(BigDecimal.valueOf(client.getBalance()).subtract(convertedAmount).doubleValue());
        }
        application.setStatus(ApplicationStatus.PAID);
        clientRepository.save(client);
        warehouseRepository.save(warehouse);
        repository.save(cbTransaction);
        return applicationMapper.toBalanceClientResponse(aCBRepository.save(application));
    }

//    public ApplicationResponse transactionByArticle(Long applicationId) {
//
//    }


    @Override
    public ApplicationResponse transactionByArticle(Long applicationId) {
        var application = aARepository.findById(applicationId)
                .orElseThrow(() -> new EntityNotFoundException("Application with id=" + applicationId + " does not exist"));

        checkRepeatAttempt(application.getStatus(), applicationId);
        var currentUser = SessionUtils.currentEmployee();
        var employeeWarehouse = warehouseRepository.findByEmployee(currentUser.getId());
        var aInTransaction = initTransaction(application)
                .warehouse(employeeWarehouse)
                .createdBy(currentUser)
                .build();
        application.setStatus(ApplicationStatus.PAID);
        if (application.getType().equals(ApplicationType.INCOME)) {
            incomeToWarehouse(application.getActualMoneyUnit(), employeeWarehouse, application.getActualAmount());
            warehouseRepository.save(employeeWarehouse);
            aInTransaction.setType(TransactionType.INCOME);
            repository.save(aInTransaction);
            return applicationMapper.toArticleInResponse(aARepository.save(application));

        } else if (application.getType().equals(ApplicationType.OUTCOME)) {
            outcomeFromWarehouse(application.getActualMoneyUnit(), employeeWarehouse, application.getActualAmount());
            aInTransaction.setType(TransactionType.OUTCOME);
            repository.save(aInTransaction);
            warehouseRepository.save(employeeWarehouse);
            return applicationMapper.toArticleOutResponse(aARepository.save(application));
        } else {
            throw new IllegalArgumentException("Choose correct application type");
        }
    }


    @Override
    public ApplicationMoneyTransferResponse transactionMoneyTransferOnRoad(Long applicationId) {
        var application = aMTRepository.findById(applicationId)
                .orElseThrow(() -> new EntityNotFoundException("Application with id=" + applicationId + " does not exist"));
        checkRepeatAttempt(application, applicationId);
        var currentUser = SessionUtils.currentEmployee();
        var employeeWarehouse = warehouseRepository.findByEmployee(currentUser.getId());

        var aMTTransaction = initTransaction(application)
                .warehouse(employeeWarehouse)
                .createdBy(currentUser)
                .type(TransactionType.OUTCOME)
                .build();
        if (application.isConvert()) {
            application.setOnRoadMoneyUnit(application.getConvertMoneyUnit());
            application.setAmountOnRoad(application.getConvertAmount());
        } else {
            application.setOnRoadMoneyUnit(application.getActualMoneyUnit());
            application.setAmountOnRoad(application.getActualAmount());
        }

        application.setTransferBy(currentUser);
        outcomeFromWarehouse(application.getActualMoneyUnit(), employeeWarehouse, application.getActualAmount());
        warehouseRepository.save(employeeWarehouse);
        application.setStatus(ApplicationStatus.ON_ROAD);
        repository.save(aMTTransaction);
        return applicationMapper.toMoneyTransferResponse(aMTRepository.save(application));

    }

    @Override
    public ApplicationMoneyTransferResponse transactionMoneyTransferDelivered(Long applicationId) {
        var application = aMTRepository.findById(applicationId)
                .orElseThrow(() -> new EntityNotFoundException("Application with id=" + applicationId + " does not exist"));
        checkRepeatAttempt(application.getStatus(), applicationId);

        var toWarehouse = application.getToWarehouse();
        var currentUser = SessionUtils.currentEmployee();
        if (!employeeRepository.existsByWarehouseIdAndId(toWarehouse.getId(), currentUser.getId())) {
            throw new IllegalArgumentException("Current user isn't belong to this warehouse id=" + toWarehouse.getId());
        }

        if (application.getAmountOnRoad() != null && application.getOnRoadMoneyUnit() !=null) {
            var incomeTransaction = MoneyTransaction.moneyTransactionBuilder().application(application)
                    .application(application)
                    .warehouse(toWarehouse)
                    .createdBy(currentUser)
                    .actualMoneyUnit(application.getOnRoadMoneyUnit())
                    .actualAmount(application.getAmountOnRoad())
                    .type(TransactionType.INCOME)
                    .build();
            application.setStatus(ApplicationStatus.PAID);
            application.setDelivered(true);
            incomeToWarehouse(application.getOnRoadMoneyUnit(), toWarehouse, application.getAmountOnRoad());
            warehouseRepository.save(toWarehouse);
            repository.save(incomeTransaction);
            return applicationMapper.toMoneyTransferResponse(aMTRepository.save(application));
        } else {
            throw new IllegalArgumentException("Choose correct application type");
        }
    }

    @Override
    public boolean checkUserBelongWarehouse(Long applicationId) {
        var application = aMTRepository.findById(applicationId)
                .orElseThrow(() -> new EntityNotFoundException("Entity with this " + applicationId + " not found!"));
        var toWarehouse = application.getToWarehouse();
        var currentUser = SessionUtils.currentEmployee();
        return employeeRepository.existsByWarehouseIdAndId(toWarehouse.getId(), currentUser.getId());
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
    }

    private boolean checkWarehouseBalance(BigDecimal warehouseBalance, BigDecimal amount) {
        return warehouseBalance.compareTo(amount) >= 0;
    }

    private void checkRepeatAttempt(ApplicationStatus status, Long applicationId) {
        if (status.equals(ApplicationStatus.PAID)) {
            throw new IllegalArgumentException("Application with id= " + applicationId + " already accepted");
        }
    }

    private void checkRepeatAttempt(ApplicationMoneyTransfer application, Long applicationId) {
        if (application.getAmountOnRoad() != null && application.getOnRoadMoneyUnit() !=null) {
            throw new IllegalArgumentException("Application with id=" + applicationId + " already accepted");
        }
    }

    private MoneyTransaction.MoneyTransactionBuilder initTransaction(Application application) {
        return MoneyTransaction.moneyTransactionBuilder().application(application)
                .application(application)
                .actualMoneyUnit(application.getActualMoneyUnit())
                .actualAmount(application.getActualAmount())
                .convert(application.isConvert())
                .convertMoneyUnit(application.getConvertMoneyUnit())
                .convertAmount(application.getConvertAmount())
                .currency(application.getCurrency());
    }

}
