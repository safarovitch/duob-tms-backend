package tj.abad.duobtms.service.impl;

import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.RandomStringUtils;
import org.springframework.core.io.Resource;
import org.springframework.data.domain.Page;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.database.model.Role;
import tj.abad.duobtms.database.projection.EmployeeOptionProjection;
import tj.abad.duobtms.database.repository.EmployeeRepository;
import tj.abad.duobtms.database.repository.RoleRepository;
import tj.abad.duobtms.database.repository.UserRepository;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.database.specification.EmployeeSpecification;
import tj.abad.duobtms.dto.EmployeeDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.mapper.EmployeeMapper;
import tj.abad.duobtms.request.ChangePasswordRequest;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.EmployeeService;
import tj.abad.duobtms.service.FileStorageService;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;
    private final RoleRepository roleRepository;
    private final EmployeeMapper employeeMapper;
    private final FileStorageService fileStorageService;
    private final WarehouseRepository warehouseRepository;
    private final UserRepository userRepository;

    Employee apply(Employee employee, EmployeeDto employeeDto) {
        if (employeeDto == null) {
            return null;
        }
        employee.setAddress(employeeDto.getAddress());
        employee.setBirthdate(employeeDto.getBirthdate());
        employee.setPhoneNumber(employeeDto.getPhoneNumber());
        employee.setUsername(employeeDto.getUsername());
        employee.setName(employeeDto.getName());
        employee.setCreatedDate(null);
        employee.setUpdatedDate(employeeDto.getUpdatedDate());
        employee.setCode(employeeDto.getCode());
        if (employeeDto.getPassword() != null) {
            employee.setPassword(bCryptPasswordEncoder.encode(employeeDto.getPassword()));
        }
        if (employeeDto.getWarehouseId() != null)
            employee.setWarehouse(warehouseRepository.getById(employeeDto.getWarehouseId()));

        return employee;
    }

    @Override
    public EmployeeDto save(EmployeeDto dto) throws DuplicateException {
        var employee = employeeMapper.employeeDtoToEmployee(dto);
        employee.setPassword(bCryptPasswordEncoder.encode(dto.getPassword()));

        if (userRepository.findByUsername(dto.getUsername()) != null) {
            throw new DuplicateException(dto.getUsername(), null, null);
        }
        if (userRepository.findByCode(dto.getCode()) != null) {
            throw new DuplicateException(null, dto.getCode(), null);
        }
        employee.setRoles(Set.copyOf(roleRepository.findAllByIdIn(dto.getRolesId())));
        return employeeMapper.employeeToEmployeeDto(employeeRepository.save(employee));

    }

    @Override
    public EmployeeDto update(EmployeeDto dto) throws DuplicateException {
        var oldEmployee = employeeRepository.findById(dto.getId());

        if (userRepository.findByUsernameAndIdNotIn(dto.getUsername(), List.of(dto.getId())) != null) {
            throw new DuplicateException(dto.getUsername(), null, null);
        }
        if (userRepository.findByCodeAndIdNotIn(dto.getCode(), List.of(dto.getId())) != null) {
            throw new DuplicateException(null, dto.getCode(), null);
        }
        var employee = apply(oldEmployee.get(), dto);
        var roles = roleRepository.findAllByIdIn(dto.getRolesId());
        employee.setRoles(new HashSet<>(roles));
        return employeeMapper.employeeToEmployeeDto(employeeRepository.save(employee));

    }

    @Override
    public void delete(Long employeeId) {
        employeeRepository.deleteById(employeeId);
    }

    @Override
    public Page<EmployeeDto> getAll(GetAllRequestParams requestParams) {
        List<Role> roles = null;
        if (!requestParams.getRolesId().isEmpty()) {
            roles = roleRepository.findAllByIdIn(requestParams.getRolesId());
        }

        var employees = employeeRepository.findAll(EmployeeSpecification.getSpecification(requestParams, roles), requestParams.page());
        return employees.map(employeeMapper::employeeToEmployeeDto);
    }

    @Override
    public List<EmployeeOptionProjection> getAll() {
        return employeeRepository.findBy(EmployeeOptionProjection.class);
    }

    @Override
    public EmployeeDto getById(Long employeeId) {
        return employeeMapper.employeeToEmployeeDto(employeeRepository.getById(employeeId));
    }

    @Override
    public void uploadProfileImage(MultipartFile file, Long employeeId) {
        var employee = employeeRepository.getById(employeeId);
        var fileName = RandomStringUtils.random(10, true, true);
        try {
            fileStorageService.upload(file, fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
        employee.setAvatar(fileName);
        employeeRepository.save(employee);
    }

    @Override
    public void deleteProfileImage(String fileName, Long employeeId) {
        fileStorageService.delete(fileName);
        var employee = employeeRepository.getById(employeeId);
        employee.setAvatar(null);
        employeeRepository.save(employee);
    }

    @Override
    public Resource loadProfileImage(String fileName) {
        return fileStorageService.load(fileName);
    }

    @Override
    public void changePassword(ChangePasswordRequest changePasswordRequest, Long employeeId) {
        var employee = employeeRepository.getById(employeeId);
        if (bCryptPasswordEncoder.matches(changePasswordRequest.getOldPassword(), employee.getPassword())) {
            employee.setPassword(bCryptPasswordEncoder.encode(changePasswordRequest.getNewPassword()));
            employeeRepository.save(employee);
        } else {
            throw new BadCredentialsException("Password incorrect");
        }
    }


}
