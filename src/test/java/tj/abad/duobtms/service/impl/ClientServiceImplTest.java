package tj.abad.duobtms.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import tj.abad.duobtms.database.model.Client;
import tj.abad.duobtms.database.repository.ClientRepository;
import tj.abad.duobtms.dto.ClientDto;
import tj.abad.duobtms.mapper.ClientMapper;

import java.time.LocalDateTime;

@ExtendWith({MockitoExtension.class})
class ClientServiceImplTest {
   /* private final ClientMapper mapper = Mappers.getMapper(ClientMapper.class);
    private ClientServiceImpl service;
    @Mock
    private ClientRepository repository;
    @Mock
    private BCryptPasswordEncoder passwordEncoder;

    @BeforeEach
    void setUp() {
        service = new ClientServiceImpl(repository, mapper, passwordEncoder);
    }

    @Test
    void save() {
        var client = Client.clientBuilder()
                .id(1L)
                .name("Dilovar Mizrobov")
                .balance(150_000)
                .placeNumber(20)
                .amount(60_000)
                .birthDate("26-07-1994")
                .address("Namat Qara 74/5")
                .phoneNumber("915400323")
                .username("dilovar")
                .code("DM-6")
                .createdDate(LocalDateTime.now())
                .updatedDate(LocalDateTime.now())
                .build();
        var clientDto = ClientDto.clientDtoBuilder()
                .name("Dilovar Mizrobov")
                .balance(150_000)
                .placeNumber(20)
                .amount(60_000)
                .birthDate("26-07-1994")
                .address("Namat Qara 74/5")
                .phoneNumber("915400323")
                .username("dilovar")
                .code("DM-6")
                .build();
    }

    @Test
    void update() {
    }

    @Test
    void delete() {
    }

    @Test
    void getAll() {
    }*/
}