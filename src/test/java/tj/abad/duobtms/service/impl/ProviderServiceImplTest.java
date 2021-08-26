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
//import tj.abad.duobtms.database.model.Provider;
//import tj.abad.duobtms.database.repository.ProviderRepository;
//import tj.abad.duobtms.dto.ProviderDto;
//import tj.abad.duobtms.exception.DuplicateException;
//import tj.abad.duobtms.mapper.ProviderMapper;
//import tj.abad.duobtms.request.GetAllRequestParams;
//import tj.abad.duobtms.service.ProviderService;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Optional;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.anyLong;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//class ProviderServiceImplTest {
//
//    private final ProviderMapper providerMapper = Mappers.getMapper(ProviderMapper.class);
//    ProviderService providerService;
//    @Mock
//    ProviderRepository providerRepository;
//
//    @BeforeEach
//    void setUp() {
//        providerService = new ProviderServiceImpl(providerRepository, providerMapper);
//    }
//
//    @Test
//    void create() throws DuplicateException {
//        ProviderDto providerDto = ProviderDto.providerDtoBuilder()
//                .name("Test")
//                .code("t0001")
//                .address("test01")
//                .phoneNumber("0101").build();
//
//        Provider provider = Provider.providerBuilder()
//                .name("Test")
//                .code("t0001")
//                .address("test01")
//                .phoneNumber("0101").build();
//
//        when(providerRepository.save(any(Provider.class))).thenReturn(provider);
//
//        var actual = providerService.create(providerDto);
//
//        assertThat(actual.getName()).isEqualTo(provider.getName());
//
//
//    }
//
//    @Test
//    void update() throws DuplicateException {
//
//        ProviderDto providerDto = ProviderDto.providerDtoBuilder()
//                .name("Test2")
//                .code("t0001")
//                .address("test01")
//                .phoneNumber("0101").build();
//
//        Provider provider = Provider.providerBuilder()
//                .name("Test")
//                .code("t0001")
//                .address("test01")
//                .phoneNumber("0101").build();
//
//        when((providerRepository.findById(anyLong()))).thenReturn(Optional.of(provider));
//        when(providerRepository.save(any(Provider.class))).thenReturn(provider);
//
//        Optional<ProviderDto> optionalProviderDto = providerService.update(1L, providerDto);
//
//        ProviderDto expected = optionalProviderDto.get();
//
//        System.out.println(expected.getName());
//
//        assertThat(expected.getName()).isEqualTo(provider.getName());
//
//    }
//
//    @Test
//    void delete() {
//
//        providerService.delete(1L);
//        verify(providerRepository, times(1)).deleteById(1L);
//    }
//
//    @Test
//    void getAll() {
//
//        var expected = createPage();
//
//        when(providerRepository.findAll(any(Specification.class), any(Pageable.class))).thenReturn(expected);
//        var actual = providerService.getAll(new GetAllRequestParams());
//
//        assertThat(actual.getContent()).isNotEmpty();
//        assertThat(actual.getContent()).hasSize(3);
//    }
//
//    @Test
//    void getById() {
//
//        Provider provider = Provider.providerBuilder()
//                .name("Test")
//                .code("t0001")
//                .address("test01")
//                .phoneNumber("0101").build();
//
//        when(providerRepository.findById(anyLong())).thenReturn(Optional.of(provider));
//
//        ProviderDto expected = providerService.getById(1L).get();
//
//        assertThat(expected.getName()).isEqualTo(provider.getName());
//
//    }
//
//
//
//    private Page<Provider> createPage() {
//        var content = List.of(
//                Provider.providerBuilder()
//                        .name("Test1")
//                        .code("t0001")
//                        .address("test01")
//                        .phoneNumber("0101")
//                        .createdDate(LocalDateTime.now())
//                        .updatedDate(LocalDateTime.now())
//                        .build(),
//                Provider.providerBuilder()
//                        .name("Test2")
//                        .code("t0002")
//                        .address("test02")
//                        .phoneNumber("0102")
//                        .createdDate(LocalDateTime.now())
//                        .updatedDate(LocalDateTime.now())
//                        .build(),
//                Provider.providerBuilder()
//                        .name("Test3")
//                        .code("t0003")
//                        .address("test03")
//                        .phoneNumber("0103")
//                        .createdDate(LocalDateTime.now())
//                        .updatedDate(LocalDateTime.now())
//                        .build()
//        );
//        return new PageImpl<>(content, PageRequest.of(1, 10), 3);
//    }
//
//}