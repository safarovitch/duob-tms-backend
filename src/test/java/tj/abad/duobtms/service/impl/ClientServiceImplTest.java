//package tj.abad.duobtms.service.impl;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mapstruct.factory.Mappers;
//import org.mockito.Mock;
//import org.mockito.junit.jupiter.MockitoExtension;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.domain.Pageable;
//import org.springframework.data.jpa.domain.Specification;
//import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
//import tj.abad.duobtms.database.model.Client;
//import tj.abad.duobtms.database.repository.ClientRepository;
//import tj.abad.duobtms.database.repository.RoleRepository;
//import tj.abad.duobtms.database.repository.UserRepository;
//import tj.abad.duobtms.dto.ClientDto;
//import tj.abad.duobtms.exception.DuplicateException;
//import tj.abad.duobtms.mapper.ClientMapper;
//import tj.abad.duobtms.request.GetAllRequestParams;
//import tj.abad.duobtms.service.ClientService;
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
//class ClientServiceImplTest {
//
//    private final ClientMapper clientMapper = Mappers.getMapper(ClientMapper.class);
//    private ClientService clientService;
//
//    @Mock
//    private BCryptPasswordEncoder bCryptPasswordEncoder;
//
//    @Mock
//    private ClientRepository clientRepository;
//
//    @Mock
//    private UserRepository userRepository;
//
//    @Mock
//    private RoleRepository roleRepository;
//
//    @BeforeEach
//    void setUp() {
//        clientService = new ClientServiceImpl(clientRepository, clientMapper, userRepository, bCryptPasswordEncoder, roleRepository);
//    }
//
//    @Test
//    void save() throws DuplicateException {
//
//        var expected = Client.clientBuilder()
//                .name("TestClient")
//                .username("clientUsername")
//                .code("cl001")
//                .password("12345")
//                .balance(1000)
//                .placeNumber(100)
//                .amount(10)
//                .birthdate("10.10.1996")
//                .address("Dushanbe")
//                .phoneNumber("987654321").build();
//
//        var expectedDto = ClientDto.clientDtoBuilder()
//                .name("TestClient")
//                .username("clientUsername")
//                .code("cl001")
//                .password("12345")
//                .balance(1000)
//                .placeNumber(100)
//                .amount(10)
//                .birthdate("10.10.1996")
//                .address("Dushanbe")
//                .phoneNumber("987654321").build();
//
//        when(clientRepository.save(any(Client.class))).thenReturn(expected);
//        when(userRepository.findByUsername(anyString())).thenReturn(null);
//        when(bCryptPasswordEncoder.encode(anyString()))
//                .thenReturn("$2a$12$8dJbYIqOxTB.FP4dWd7MWutuB3ikF4PX4lmPNB1g0EQxaon5wEvf2");
//
//        var actual = clientService.save(expectedDto);
//
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//
//
//    }
//
////    @Test
////    void update() throws DuplicateException {
////
////        var expected = Client.clientBuilder()
////                .name("TestClient")
////                .username("clientUsername")
////                .code("cl001")
////                .password("12345")
////                .balance(1000)
////                .placeNumber(100)
////                .amount(10)
////                .birthDate("10.10.1996")
////                .address("Dushanbe")
////                .phoneNumber("987654321").build();
////
////        var expectedDto = ClientDto.clientDtoBuilder()
////                .name("TestClient")
////                .username("clientUsername")
////                .code("cl001")
////                .password("12345")
////                .balance(1000)
////                .placeNumber(100)
////                .amount(10)
////                .birthDate("10.10.1996")
////                .address("Dushanbe")
////                .phoneNumber("987654321").build();
////
////        when(clientRepository.save(any(Client.class))).thenReturn(expected);
////        when(userRepository.findByUsernameAndIdNotIn(anyString(), List.of(anyLong())))
////                .thenReturn(null);
////        when(bCryptPasswordEncoder.encode(anyString()))
////                .thenReturn("$2a$12$8dJbYIqOxTB.FP4dWd7MWutuB3ikF4PX4lmPNB1g0EQxaon5wEvf2");
////
////        var actual = clientService.update(expectedDto);
////
////        assertThat(actual.getName()).isEqualTo(expected.getName());
////
////    }
//
//    @Test
//    void delete() {
//
//        var expected = Client.clientBuilder()
//                .name("TestClient")
//                .username("clientUsername")
//                .code("cl001")
//                .password("12345")
//                .balance(1000)
//                .placeNumber(100)
//                .amount(10)
//                .birthdate("10.10.1996")
//                .address("Dushanbe")
//                .phoneNumber("987654321").build();
//
//        when(clientRepository.getById(1L)).thenReturn(expected);
//        when(clientRepository.save(expected)).thenReturn(expected);
//
//        clientService.delete(1L);
//
//        verify(clientRepository, times(1)).getById(1L);
//        verify(clientRepository, times(1)).save(expected);
//
//    }
//
//    @Test
//    void getAll() {
//
//        var expected = createPage();
//
//        when(clientRepository.findAll(any(Specification.class), any(Pageable.class))).thenReturn(expected);
//        var actual = clientService.getAll(new GetAllRequestParams());
//
//        assertThat(actual.getContent()).isNotEmpty();
//        assertThat(actual.getContent()).hasSize(3);
//
//    }
//
//    private Page<Client> createPage() {
//        var content = List.of(Client.clientBuilder()
//                        .name("TestClient")
//                        .username("clientUsername")
//                        .code("cl001")
//                        .password("12345")
//                        .balance(1000)
//                        .placeNumber(100)
//                        .amount(10)
//                        .birthdate("10.10.1996")
//                        .address("Dushanbe")
//                        .phoneNumber("987654321").build(),
//                Client.clientBuilder()
//                        .name("TestClient")
//                        .username("clientUsername")
//                        .code("cl001")
//                        .password("12345")
//                        .balance(1000)
//                        .placeNumber(100)
//                        .amount(10)
//                        .birthdate("10.10.1996")
//                        .address("Dushanbe")
//                        .phoneNumber("987654321").build(),
//                Client.clientBuilder()
//                        .name("TestClient")
//                        .username("clientUsername")
//                        .code("cl001")
//                        .password("12345")
//                        .balance(1000)
//                        .placeNumber(100)
//                        .amount(10)
//                        .birthdate("10.10.1996")
//                        .address("Dushanbe")
//                        .phoneNumber("987654321").build());
//        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
//    }
//}