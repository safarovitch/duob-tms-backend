//package tj.abad.duobtms.service.impl;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.jpa.domain.Specification;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import tj.abad.duobtms.database.model.Employee;
//import tj.abad.duobtms.database.repository.EmployeeRepository;
//import tj.abad.duobtms.database.repository.RoleRepository;
//import tj.abad.duobtms.database.repository.UserRepository;
//import tj.abad.duobtms.database.repository.WarehouseRepository;
//import tj.abad.duobtms.dto.EmployeeDto;
//import tj.abad.duobtms.exception.DuplicateException;
//import tj.abad.duobtms.mapper.EmployeeMapper;
//import tj.abad.duobtms.request.GetAllRequestParams;
//import tj.abad.duobtms.service.EmployeeService;
//import tj.abad.duobtms.service.FileStorageService;
//
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.anyString;
//import static org.mockito.Mockito.*;
//
//
//@ExtendWith(MockitoExtension.class)
//class EmployeeServiceImplTest {
//
//    private final EmployeeMapper employeeMapper = new EmployeeMapper();
//    private EmployeeService employeeService;
//
//    @Mock
//    private EmployeeRepository employeeRepository;
//
//    @Mock
//    private BCryptPasswordEncoder bCryptPasswordEncoder;
//
//    @Mock
//    private RoleRepository roleRepository;
//
//    @Mock
//    private FileStorageService fileStorageService;
//
//    @Mock
//    private WarehouseRepository warehouseRepository;
//
//    @Mock
//    private UserRepository userRepository;
//
//    @BeforeEach
//    void setUp() {
//        employeeService = new EmployeeServiceImpl(employeeRepository, bCryptPasswordEncoder,
//                roleRepository, employeeMapper, fileStorageService, warehouseRepository, userRepository);
//    }
//
//
//    @Test
//    void save() throws DuplicateException {
//
//        var expected = Employee.employeeBuilder()
//                .name("Test")
//                .birthdate("26-07-1994")
//                .address("Namat Qara 74/5")
//                .phoneNumber("915400323")
//                .username("dilovar")
//                .code("DM-6")
//                .build();
//
//        var expectedDto = EmployeeDto.employeeDtoBuilder()
//                .name("Test")
//                .birthdate("26-07-1994")
//                .address("Namat Qara 74/5")
//                .phoneNumber("915400323")
//                .username("dilovar")
//                .password("12345")
//                .code("DM-6")
//                .build();
//
//        when(employeeRepository.save(any(Employee.class))).thenReturn(expected);
//        when(userRepository.findByUsername(anyString())).thenReturn(null);
//        when(bCryptPasswordEncoder.encode(anyString())).thenReturn("12345");
//
//        var actual = employeeService.save(expectedDto);
//
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//
//    }
//
////    @Test
////    void update() {
////
////    }
//
//    @Test
//    void delete() {
//        var expected = Employee.employeeBuilder()
//                .name("Test")
//                .birthdate("26-07-1994")
//                .address("Namat Qara 74/5")
//                .phoneNumber("915400323")
//                .username("dilovar")
//                .code("DM-6")
//                .build();
//
//        when(employeeRepository.getById(1L)).thenReturn(expected);
//        when(employeeRepository.save(expected)).thenReturn(expected);
//
//        employeeService.delete(1L);
//
//        verify(employeeRepository, times(1)).getById(1L);
//        verify(employeeRepository, times(1)).save(expected);
//
//
//    }
//
//    @Test
//    void getAll() {
//
//        var expected = createPage();
//
//        when(employeeRepository.findAll(any(Specification.class), any(Pageable.class))).thenReturn(expected);
//        var actual = employeeService.getAll(new GetAllRequestParams());
//
//        assertThat(actual.getContent()).isNotEmpty();
//        assertThat(actual.getContent()).hasSize(3);
//
//    }
//
//    @Test
//    void getById() {
//
//        var actual = Employee.employeeBuilder()
//                .name("Test")
//                .birthdate("26-07-1994")
//                .address("Namat Qara 74/5")
//                .phoneNumber("915400323")
//                .username("dilovar")
//                .code("DM-6")
//                .build();
//
//        when(employeeRepository.getById(anyLong())).thenReturn(actual);
//
//        var expected = employeeService.getById(1L);
//
//        assertThat(expected.getName()).isEqualTo(actual.getName());
//    }
//
//    @Test
//    void uploadProfileImage() {
//    }
//
//    @Test
//    void deleteProfileImage() {
//    }
//
//    @Test
//    void loadProfileImage() {
//    }
//
//    @Test
//    void changePassword() {
//    }
//
//    private Page<Employee> createPage() {
//        var content = List.of(Employee.employeeBuilder().id(1L)
//                        .name("Test1")
//                        .birthdate("26-07-1994")
//                        .address("Namat Qara 74/5")
//                        .phoneNumber("915400323")
//                        .username("dilovar1")
//                        .code("DM-6")
//                        .build(),
//                Employee.employeeBuilder().id(2L)
//                        .name("Test2")
//                        .birthdate("26-07-1994")
//                        .address("Namat Qara 74/5")
//                        .phoneNumber("915400323")
//                        .username("dilovar2")
//                        .code("DM-6")
//                        .build(),
//                Employee.employeeBuilder().id(3L)
//                        .name("Test3")
//                        .birthdate("26-07-1994")
//                        .address("Namat Qara 74/5")
//                        .phoneNumber("915400323")
//                        .username("dilovar3")
//                        .code("DM-6")
//                        .build());
//        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
//    }
//}