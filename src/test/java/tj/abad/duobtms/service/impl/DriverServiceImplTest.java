package tj.abad.duobtms.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.Driver;
import tj.abad.duobtms.database.repository.DriverRepository;
import tj.abad.duobtms.dto.DriverDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.mapper.DriverMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.service.DriverService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DriverServiceImplTest {

    private final DriverMapper driverMapper = Mappers.getMapper(DriverMapper.class);
    private DriverService driverService;

    @Mock
    private DriverRepository driverRepository;

    @BeforeEach
    void setUp() {
        driverService = new DriverServiceImpl(driverRepository, driverMapper);
    }


    @Test
    void create() throws DuplicateException {
        var driverDto = DriverDto.driverBuilder()
                .name("Test")
                .address("test01")
                .phoneNumber("0101").build();
        var driver = Driver.driverBuilder()
                .name("Test")
                .address("test01")
                .phoneNumber("0101").build();

        when(driverRepository.save(any(Driver.class))).thenReturn(driver);

        var actual = driverService.create(driverDto);

        assertThat(actual.getName()).isEqualTo(driver.getName());
    }

    @Test
    void update() throws DuplicateException {
        var driverDto = DriverDto.driverBuilder()
                .name("Test2")
                .address("test01")
                .phoneNumber("0101").build();
        var driver = Driver.driverBuilder()
                .name("Test")
                .address("test01")
                .phoneNumber("0101").build();

        when((driverRepository.findById(anyLong()))).thenReturn(Optional.of(driver));
        when(driverRepository.save(any(Driver.class))).thenReturn(driver);

        var result = driverService.update(1L, driverDto);
        var expected = result.get();

        assertThat(expected.getName()).isEqualTo(driver.getName());
    }

    @Test
    void delete() {
        driverService.delete(1L);

        verify(driverRepository, times(1)).deleteById(1L);
    }

    @Test
    void getById() {
        var driver = Driver.driverBuilder()
                .name("Test")
                .address("test01")
                .phoneNumber("0101").build();

        when(driverRepository.findById(anyLong())).thenReturn(Optional.of(driver));

        var expected = driverService.getById(1L).get();

        assertThat(expected.getName()).isEqualTo(driver.getName());

    }

//    @Test
//    void getAll() {
//        var expected = createPage();
//
//        when(driverRepository.findAll(any(Specification.class), any(Pageable.class))).thenReturn(expected);
//
//        var actual = driverService.getAll(new GetAllRequestParams());
//
//        assertThat(actual.getContent()).isNotEmpty();
//        assertThat(actual.getContent()).hasSize(3);
//    }


    private Page<Driver> createPage() {
        var content = List.of(
                Driver.driverBuilder()
                        .name("Test1")
                        .address("test01")
                        .phoneNumber("0101")
                        .createdDate(LocalDateTime.now())
                        .updatedDate(LocalDateTime.now())
                        .build(),
                Driver.driverBuilder()
                        .name("Test2")
                        .address("test02")
                        .phoneNumber("0102")
                        .createdDate(LocalDateTime.now())
                        .updatedDate(LocalDateTime.now())
                        .build(),
                Driver.driverBuilder()
                        .name("Test3")
                        .address("test03")
                        .phoneNumber("0103")
                        .createdDate(LocalDateTime.now())
                        .updatedDate(LocalDateTime.now())
                        .build());
        return new PageImpl<>(content, PageRequest.of(1, 10), 3);
    }
}