package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import tj.abad.duobtms.database.repository.EmployeeAccountRepository;
import tj.abad.duobtms.database.repository.EmployeeRepository;
import tj.abad.duobtms.mapper.EmployeeAccountMapper;
import tj.abad.duobtms.request.EmployeeAccountGetRequest;
import tj.abad.duobtms.request.EmployeeAccountRequest;
import tj.abad.duobtms.response.EmployeeAccountDetailProjection;
import tj.abad.duobtms.response.EmployeeAccountProjection;
import tj.abad.duobtms.service.EmployeeAccountService;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EmployeeAccountServiceImpl implements EmployeeAccountService {
    private final EmployeeRepository employeeRepository;
    private final EmployeeAccountRepository employeeAccountRepository;
    private final EmployeeAccountMapper employeeAccountMapper;

    @Override
    public EmployeeAccountDetailProjection save(EmployeeAccountRequest employeeAccountRequest) {
        var employeeAccount = employeeAccountRepository.save(employeeAccountMapper.toEntity(employeeAccountRequest));
        return employeeAccountRepository.findEmployeeAccountById(employeeAccount.getId());
    }

    @Override
    public EmployeeAccountDetailProjection update(EmployeeAccountRequest employeeAccountRequest) {
        var employeeAccount = employeeAccountMapper.apply(employeeAccountRequest, employeeAccountRepository.getById(employeeAccountRequest.getId()));
        return employeeAccountRepository.findEmployeeAccountById(employeeAccount.getId());
    }

    @Override
    public void delete(Long employeeAccountId) {
        employeeAccountRepository.deleteById(employeeAccountId);
    }

    @Override
    public List<EmployeeAccountProjection> getAll() {
        return employeeRepository.findAllByAccountabilityTrueOrderById();
    }

    @Override
    public List<EmployeeAccountDetailProjection> getAllByEmployeeId(Long employeeId, EmployeeAccountGetRequest request) {
        if (request.getFrom() != null && request.getType() != null) {
            return employeeAccountRepository.findAllByEmployeeIdAndCreatedDateBetweenAndType(employeeId, request.getFrom(), request.getTo(), request.getType());
        } else if (request.getFrom() != null) {
            return employeeAccountRepository.findAllByEmployeeIdAndCreatedDateBetween(employeeId, request.getFrom(), request.getTo());
        } else if (request.getType() != null) {
            return employeeAccountRepository.findAllByEmployeeIdAndType(employeeId, request.getType());
        } else {
            return employeeAccountRepository.findAllByEmployeeId(employeeId);
        }
    }
}
