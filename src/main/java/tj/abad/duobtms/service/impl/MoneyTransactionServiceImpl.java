//package tj.abad.duobtms.service.impl;
//
//import lombok.RequiredArgsConstructor;
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import tj.abad.duobtms.database.model.*;
//import tj.abad.duobtms.database.repository.*;
//import tj.abad.duobtms.exception.EntityNotFoundException;
//import tj.abad.duobtms.mapper.ApplicationMapper;
//import tj.abad.duobtms.response.IncomeApplicationArticleResponse;
//import tj.abad.duobtms.response.IncomeApplicationBalanceClientResponse;
//import tj.abad.duobtms.response.OutcomeApplicationResponse;
//import tj.abad.duobtms.response.OutcomeApplicationTransferWarehouseResponse;
//import tj.abad.duobtms.service.MoneyTransactionService;
//import tj.abad.duobtms.utils.SessionUtils;
//
//import java.math.BigDecimal;
//
//@Transactional
//@RequiredArgsConstructor
//@Service
//public class MoneyTransactionServiceImpl implements MoneyTransactionService {
//    private final ApplicationRepository applicationRepository;
//    private final ClientRepository clientRepository;
//    private final MoneyTransactionRepository repository;
//    private final WarehouseRepository warehouseRepository;
//    private final EmployeeRepository employeeRepository;
//    private final ApplicationMapper applicationMapper;
//
//    @Override
//    public IncomeApplicationBalanceClientResponse fillClientBalance(Long applicationId) {
//        var application = applicationRepository.getById(applicationId);
//
//        var currentUser = SessionUtils.currentEmployee();
//        var warehouse = warehouseRepository.findByEmployee(currentUser.getId());
//        var client = clientRepository.findById(application.getClient().getId())
//                .orElseThrow(() -> new EntityNotFoundException("Entity with " + " not found"));
//        checkRepeatAttempt(application.getApplicationStatus(), applicationId);
//        var incomeTransaction = MoneyTransaction.moneyTransactionBuilder()
//                .application(application)
//                .moneyUnit(application.getMoneyUnit())
//                .warehouse(warehouse)
//                .createdBy(currentUser)
//                .amount(application.getAmount())
//                .currencyUSD(application.getCurrency())
//                .moneyUnit(application.getMoneyUnit())
//                .build();
//        if (application.getApplicationType().equals(ApplicationType.INCOME_FILL_CLIENT_BALANCE)) {
//            incomeTransaction.setType(TransactionType.INCOME_FILL_CLIENT_BALANCE);
//            incomeToWarehouse(application.getMoneyUnit(), warehouse, application.getAmount());
//            client.setBalance(BigDecimal.valueOf(client.getBalance()).add(application.getTotalUSD()).doubleValue());
//
//        } else {
//            incomeTransaction.setType(TransactionType.OUTCOME_RETURN_CLIENT_BALANCE);
//            outcomeFromWarehouse(application.getMoneyUnit(), warehouse, application.getAmount());
//            client.setBalance(BigDecimal.valueOf(client.getBalance()).subtract(application.getTotalUSD()).doubleValue());
//        }
//        application.setApplicationStatus(ApplicationStatus.PAID);
//        clientRepository.save(client);
//        warehouseRepository.save(warehouse);
//        repository.save(incomeTransaction);
//        return applicationMapper.toResponseBalanceClient(applicationRepository.save(application));
//    }
//
//    @Override
//    public IncomeApplicationArticleResponse incomeByArticle(Long applicationId) {
//        var application = applicationRepository.findById(applicationId)
//                .orElseThrow(() -> new EntityNotFoundException("Entity with this" + applicationId + "not found!"));
//        checkRepeatAttempt(application.getApplicationStatus(), applicationId);
//        var currentUser = SessionUtils.currentEmployee();
//        var employeeWarehouse = warehouseRepository.findByEmployee(currentUser.getId());
//        if (application.getApplicationType().equals(ApplicationType.INCOME_BY_ARTICLE)) {
//            var incomeTransaction = MoneyTransaction.moneyTransactionBuilder()
//                    .application(application)
//                    .warehouse(employeeWarehouse)
//                    .createdBy(currentUser)
//                    .moneyUnit(application.getMoneyUnit())
//                    .amount(application.getAmount())
//                    .moneyUnit(application.getMoneyUnit())
//                    .type(TransactionType.INCOME_BY_ARTICLE)
//                    .build();
//            incomeToWarehouse(application.getMoneyUnit(), employeeWarehouse, application.getAmount());
//            application.setApplicationStatus(ApplicationStatus.PAID);
//            warehouseRepository.save(employeeWarehouse);
//            repository.save(incomeTransaction);
//            return applicationMapper.toResponseArticle(applicationRepository.save(application));
//        } else {
//            throw new IllegalArgumentException("Choose correct application type");
//        }
//    }
//
//    @Override
//    public OutcomeApplicationResponse outcomeByArticle(Long applicationId) {
//        var application = applicationRepository.findById(applicationId)
//                .orElseThrow(() -> new EntityNotFoundException("Entity with this" + applicationId + "not found!"));
//        checkRepeatAttempt(application.getApplicationStatus(), applicationId);
//        var currentUser = SessionUtils.currentEmployee();
//        var employeeWarehouse = warehouseRepository.findByEmployee(currentUser.getId());
//        if (application.getApplicationType().equals(ApplicationType.OUTCOME_BY_ARTICLE)) {
//            var outcomeTransaction = MoneyTransaction.moneyTransactionBuilder()
//                    .application(application)
//                    .warehouse(employeeWarehouse)
//                    .createdBy(currentUser)
//                    .moneyUnit(application.getMoneyUnit())
//                    .amount(application.getAmount())
//                    .moneyUnit(application.getMoneyUnit())
//                    .type(TransactionType.OUTCOME_BY_ARTICLE)
//                    .build();
//            outcomeFromWarehouse(application.getMoneyUnit(), employeeWarehouse, application.getAmount());
//            application.setApplicationStatus(ApplicationStatus.PAID);
//            warehouseRepository.save(employeeWarehouse);
//            repository.save(outcomeTransaction);
//            return applicationMapper.toResponseOutcome(applicationRepository.save(application));
//        } else {
//            throw new IllegalArgumentException("Choose correct application type");
//        }
//    }
//
//    @Override
//    public OutcomeApplicationTransferWarehouseResponse outcomeTransferToMoneyOnRoad(Long applicationId) {
//        var application = applicationRepository.findById(applicationId)
//                .orElseThrow(() -> new EntityNotFoundException("Entity with this" + applicationId + "not found!"));
//        var currentUser = SessionUtils.currentEmployee();
//
//        checkRepeatAttempt(application, applicationId);
//        var warehouse = warehouseRepository.findByEmployee(currentUser.getId());
//        if (application.getApplicationType().equals(ApplicationType.OUTCOME_TRANSFER_WAREHOUSE)) {
//            var outcomeTransaction = MoneyOnRoad.moneyOnRoadBuilder()
//                    .application(application)
//                    .createdBy(currentUser)
//                    .build();
//            outcomeFromWarehouse(application.getMoneyUnit(), warehouse, application.getAmount());
//            warehouseRepository.save(warehouse);
//            application.setApplicationStatus(ApplicationStatus.ON_ROAD);
//            application.setMoneyOnRoad(outcomeTransaction);
//            return applicationMapper.toResponseOutcomeTransferWarehouse(applicationRepository.save(application));
//        } else {
//            throw new IllegalArgumentException("Choose correct application type");
//        }
//    }
//
//    @Override
//    public OutcomeApplicationTransferWarehouseResponse incomeTransferWarehouse(Long applicationId) {
//        var application = applicationRepository.findById(applicationId)
//                .orElseThrow(() -> new EntityNotFoundException("Entity with this" + applicationId + "not found!"));
//        var toWarehouse = application.getToWarehouse();
//        var currentUser = SessionUtils.currentEmployee();
//        if (!employeeRepository.existsByWarehouseIdAndId(toWarehouse.getId(), currentUser.getId())) {
//            throw new IllegalArgumentException("Current user isn't belong to this warehouse " + toWarehouse.getId());
//        }
//        checkRepeatAttempt(application.getApplicationStatus(), applicationId);
//        var moneyOnRoad = moneyOnRoadRepository.findByApplicationId(applicationId)
//                .orElseThrow(() -> new EntityNotFoundException("Entity with this" + applicationId + "not found!"));
//        if (application.getApplicationType().equals(ApplicationType.OUTCOME_TRANSFER_WAREHOUSE)) {
//            var incomeTransaction = MoneyTransaction.moneyTransactionBuilder()
//                    .application(application)
//                    .warehouse(toWarehouse)
//                    .moneyOnRoad(moneyOnRoad)
//                    .createdBy(currentUser)
//                    .amount(application.getAmount())
//                    .moneyUnit(application.getMoneyUnit())
//                    .type(TransactionType.TRANSFER_TO_WAREHOUSE)
//                    .build();
//            incomeToWarehouse(application.getMoneyUnit(), toWarehouse, application.getAmount());
//            application.setApplicationStatus(ApplicationStatus.PAID);
//            moneyOnRoad.setDelivered(true);
//            warehouseRepository.save(toWarehouse);
//            repository.save(incomeTransaction);
//            return applicationMapper.toResponseOutcomeTransferWarehouse(applicationRepository.save(application));
//        } else {
//            throw new IllegalArgumentException("Choose correct application type");
//        }
//    }
//
//    @Override
//    public boolean checkUserBelongWarehouse(Long applicationId) {
//        var application = applicationRepository.findById(applicationId)
//                .orElseThrow(() -> new EntityNotFoundException("Entity with this " + applicationId + " not found!"));
//        var toWarehouse = application.getToWarehouse();
//        var currentUser = SessionUtils.currentEmployee();
//        return employeeRepository.existsByWarehouseIdAndId(toWarehouse.getId(), currentUser.getId());
//    }
//
//    private void incomeToWarehouse(MoneyUnit moneyUnit, Warehouse warehouse, BigDecimal amount) {
//        switch (moneyUnit) {
//            case RUB:
//                warehouse.setMoneyBalanceRUB(warehouse.getMoneyBalanceRUB().add(amount));
//                break;
//            case TJS:
//                warehouse.setMoneyBalanceTJS(warehouse.getMoneyBalanceTJS().add(amount));
//                break;
//            case USD:
//                warehouse.setMoneyBalanceUSD(warehouse.getMoneyBalanceUSD().add(amount));
//                break;
//            case CNY:
//                warehouse.setMoneyBalanceCNY(warehouse.getMoneyBalanceCNY().add(amount));
//                break;
//        }
//    }
//
//    private void outcomeFromWarehouse(MoneyUnit moneyUnit, Warehouse warehouse, BigDecimal amount) {
//        switch (moneyUnit) {
//            case RUB:
//                if (!checkBalance(warehouse.getMoneyBalanceRUB(), amount)) {
//                    throw new IllegalArgumentException("This " + amount + "greeter then warehouse balance");
//                }
//                warehouse.setMoneyBalanceRUB(warehouse.getMoneyBalanceRUB().subtract(amount));
//                break;
//            case TJS:
//                if (!checkBalance(warehouse.getMoneyBalanceTJS(), amount)) {
//                    throw new IllegalArgumentException("This " + amount + "greeter then warehouse balance");
//                }
//                warehouse.setMoneyBalanceTJS(warehouse.getMoneyBalanceTJS().subtract(amount));
//                break;
//            case USD:
//                if (!checkBalance(warehouse.getMoneyBalanceUSD(), amount)) {
//                    throw new IllegalArgumentException("This " + amount + "greeter then warehouse balance");
//                }
//                warehouse.setMoneyBalanceUSD(warehouse.getMoneyBalanceUSD().subtract(amount));
//                break;
//            case CNY:
//                if (!checkBalance(warehouse.getMoneyBalanceCNY(), amount)) {
//                    throw new IllegalArgumentException("This " + amount + "greeter then warehouse balance");
//                }
//                warehouse.setMoneyBalanceCNY(warehouse.getMoneyBalanceCNY().subtract(amount));
//                break;
//        }
//    }
//
//    private boolean checkBalance(BigDecimal warehouseBalance, BigDecimal amount) {
//        return warehouseBalance.compareTo(amount) >= 0;
//    }
//
//    private void checkRepeatAttempt(ApplicationStatus applicationStatus, Long applicationId) {
//        if (applicationStatus.equals(ApplicationStatus.PAID)) {
//            throw new IllegalArgumentException("Application with this " + applicationId + " already accepted");
//        }
//    }
//
//    private void checkRepeatAttempt(Application application, Long applicationId) {
//        if (application.getMoneyOnRoad() != null) {
//            throw new IllegalArgumentException("Application with this " + applicationId + " already accepted");
//        }
//    }
//}
