package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import tj.abad.duobtms.database.model.*;
import tj.abad.duobtms.database.repository.EmployeeAccountRepository;
import tj.abad.duobtms.database.repository.EmployeeRepository;
import tj.abad.duobtms.mapper.EmployeeAccountMapper;
import tj.abad.duobtms.request.EmployeeAccountGetRequest;
import tj.abad.duobtms.request.EmployeeAccountRequest;
import tj.abad.duobtms.response.EmployeeAccountDetailProjection;
import tj.abad.duobtms.response.EmployeeAccountProjection;
import tj.abad.duobtms.response.ImageResponse;
import tj.abad.duobtms.service.EmployeeAccountService;
import tj.abad.duobtms.service.FileStorageService;
import tj.abad.duobtms.service.MoneyTransactionService;
import tj.abad.duobtms.service.WarehouseService;
import tj.abad.duobtms.utils.SessionUtils;

import java.io.IOException;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EmployeeAccountServiceImpl implements EmployeeAccountService {
    private final EmployeeRepository employeeRepository;
    private final EmployeeAccountRepository employeeAccountRepository;
    private final EmployeeAccountMapper employeeAccountMapper;
    private final WarehouseService warehouseService;
    private final MoneyTransactionService moneyTransactionService;
    private final FileStorageService fileStorageService;

    @Override
    public EmployeeAccountDetailProjection save(EmployeeAccountRequest employeeAccountRequest) {
        var employeeAccount = employeeAccountRepository.save(employeeAccountMapper.toEntity(employeeAccountRequest));
        return employeeAccountRepository.findEmployeeAccountById(employeeAccount.getId());
    }

    @Override
    public EmployeeAccountDetailProjection update(EmployeeAccountRequest employeeAccountRequest) {
        var employeeAccount = employeeAccountRepository.save(employeeAccountMapper.apply(employeeAccountRequest, employeeAccountRepository.getById(employeeAccountRequest.getId())));
        return employeeAccountRepository.findEmployeeAccountById(employeeAccount.getId());
    }

    @Override
    public void delete(Long employeeAccountId) {
        employeeAccountRepository.deleteById(employeeAccountId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<EmployeeAccountProjection> getAll() {
        return employeeRepository.findAllByAccountabilityTrueOrderById();
    }

    @Override
    @Transactional(readOnly = true)
    public Page<EmployeeAccountDetailProjection> getAllByEmployeeId(Long employeeId, EmployeeAccountGetRequest request) {
        if (request.getFrom() != null && request.getType() != null) {
            return employeeAccountRepository.findAllByEmployeeIdAndUpdatedDateBetweenAndType(employeeId, request.parsedFrom(), request.parsedTo(), request.getType(), request.page());
        } else if (request.getFrom() != null) {
            return employeeAccountRepository.findAllByEmployeeIdAndUpdatedDateBetween(employeeId, request.parsedFrom(), request.parsedTo(), request.page());
        } else if (request.getType() != null) {
            return employeeAccountRepository.findAllByEmployeeIdAndType(employeeId, request.getType(), request.page());
        } else {
            return employeeAccountRepository.findAllByEmployeeId(employeeId, request.page());
        }
    }

    @Override
    public void cashierConfirmation(Long employeeAccountId) {
        var employeeAccount = employeeAccountRepository.getById(employeeAccountId);
        var employee = employeeAccount.getEmployee();
        var warehouse = employee.getWarehouse();
        employeeAccount.setCashierConfirmation(true);
        if (employeeAccount.getType() == EmployeeAccountType.PAYMENT) {
            payment(employeeAccount, employee, warehouse);
        } else if (employeeAccount.getType() == EmployeeAccountType.MONEY_STATEMENT) {
            moneyStatement(employeeAccount, employee);
        } else if (employeeAccount.getType() == EmployeeAccountType.REFUND) {
            refund(employeeAccount, employee, warehouse);
        }
        employeeAccountRepository.save(employeeAccount);
    }

    void moneyStatement(EmployeeAccount employeeAccount, Employee employee) {
        employee.setSecondaryBalance(employee.getSecondaryBalance().subtract(employeeAccount.getConvertAmount()));
        employee.setBalanceUSD(employee.getBalanceUSD().subtract(employeeAccount.getActualAmount()));
        employeeRepository.save(employee);
    }

    void refund(EmployeeAccount employeeAccount, Employee employee, Warehouse warehouse) {
        moneyTransactionService.income(
                MoneyTransaction.moneyTransactionBuilder()
                        .warehouse(warehouse)
                        .employeeAccount(employeeAccount)
                        .actualAmount(employeeAccount.getActualAmount())
                        .actualMoneyUnit(employeeAccount.getActualMoneyUnit())
                        .convertAmount(employeeAccount.getConvertAmount())
                        .convertMoneyUnit(employeeAccount.getConvertMoneyUnit())
                        .currency(employeeAccount.getCurrency())
                        .totalAmount(employeeAccount.getTotalAmount())
                        .createdBy(SessionUtils.currentEmployee())
                        .type(TransactionType.INCOME)
                        .build()
        );
        warehouseService.income(warehouse, employeeAccount.getActualAmount(), employeeAccount.getConvertAmount());

        employee.setSecondaryBalance(employee.getSecondaryBalance().subtract(employeeAccount.getConvertAmount()));
        employee.setBalanceUSD(employee.getBalanceUSD().subtract(employeeAccount.getActualAmount()));
        employeeRepository.save(employee);
    }

    void payment(EmployeeAccount employeeAccount, Employee employee, Warehouse warehouse) {
        moneyTransactionService.outcome(
                MoneyTransaction.moneyTransactionBuilder()
                        .warehouse(warehouse)
                        .employeeAccount(employeeAccount)
                        .actualAmount(employeeAccount.getActualAmount())
                        .actualMoneyUnit(employeeAccount.getActualMoneyUnit())
                        .convertAmount(employeeAccount.getConvertAmount())
                        .convertMoneyUnit(employeeAccount.getConvertMoneyUnit())
                        .currency(employeeAccount.getCurrency())
                        .totalAmount(employeeAccount.getTotalAmount())
                        .createdBy(SessionUtils.currentEmployee())
                        .type(TransactionType.OUTCOME)
                        .build()
        );
        warehouseService.outcome(warehouse, employeeAccount.getActualAmount(), employeeAccount.getConvertAmount());

        employee.setSecondaryBalance(employee.getSecondaryBalance().add(employeeAccount.getConvertAmount()));
        employee.setBalanceUSD(employee.getBalanceUSD().add(employeeAccount.getActualAmount()));
        employeeRepository.save(employee);
    }

    @Override
    public void adminConfirmation(Long employeeAccountId) {
        var employeeAccount = employeeAccountRepository.getById(employeeAccountId);
        employeeAccount.setAdminConfirmation(true);
        employeeAccountRepository.save(employeeAccount);
    }

    @Override
    public ImageResponse uploadFile(MultipartFile file, Long employeeAccountId) {
        var employeeAccount = employeeAccountRepository.getById(employeeAccountId);
        var fileName = RandomStringUtils.random(10, true, true);
        try {
            fileStorageService.upload(file, fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
        employeeAccount.setImagePath(fileName);
        employeeAccountRepository.save(employeeAccount);
        return new ImageResponse(fileName);
    }

    @Override
    public void deleteFile(Long employeeAccountId) {
        var employeeAccount = employeeAccountRepository.getById(employeeAccountId);
        fileStorageService.delete(employeeAccount.getImagePath());
        employeeAccount.setImagePath(null);
        employeeAccountRepository.save(employeeAccount);
    }

    @Override
    public Resource loadFile(String fileName) {
        return fileStorageService.load(fileName);
    }
}
