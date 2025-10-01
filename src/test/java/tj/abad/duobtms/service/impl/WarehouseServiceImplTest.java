package tj.abad.duobtms.service.impl;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mapstruct.factory.Mappers;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.database.repository.IncomeCargoRepository;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.dto.WarehouseDto;
import tj.abad.duobtms.mapper.IncomeCargoMapper;
import tj.abad.duobtms.mapper.WarehouseMapper;
import tj.abad.duobtms.request.GetAllRequestParams;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.verify;

@ExtendWith({MockitoExtension.class})
class WarehouseServiceImplTest {

    private final WarehouseMapper mapper = Mappers.getMapper(WarehouseMapper.class);
    private WarehouseServiceImpl service;
    @Mock
    private WarehouseRepository repository;

    @Mock
    private IncomeCargoRepository incomeCargoRepository;

    @Mock
    private IncomeCargoMapper incomeCargoMapper;

    @BeforeEach
    void setUp() {
        service = new WarehouseServiceImpl(repository, mapper, incomeCargoRepository, incomeCargoMapper);
    }

    @Test
    void test_create_should_return_newWarehouse() throws DuplicateKeyException {
        var warehouse = Warehouse.warehouseBuilder()
                .id(1L)
                .name("Skladi Dushanbe")
                .createdDate(LocalDateTime.now())
                .updatedDate(LocalDateTime.now())
                .build();

        var warehouseDto = WarehouseDto.warehouseDtoBuilder()
                .name("Skladi Dushanbe")
                .build();

        given(repository.save(any(Warehouse.class))).willReturn(warehouse);

        var actualWarehouse = service.create(warehouseDto);

        assertThat(actualWarehouse).isNotNull();
        assertThat(actualWarehouse.getId()).isEqualTo(1L);
        assertThat(actualWarehouse.getName()).isEqualTo(warehouseDto.getName());

        verify(repository).save(any(Warehouse.class));
    }

//    @Test
//    void test_update_should_update_warehouse() throws DuplicateException {
//        var expected = Optional.ofNullable(Warehouse.warehouseBuilder()
//                .id(1L)
//                .name("Skladi Xorug")
//                .updatedDate(LocalDateTime.now())
//                .build());
//
//        var warehouseDto = WarehouseDto.warehouseDtoBuilder()
//                .id(1L)
//                .name("Skladi Xorug")
//                .build();
//
//        given(repository.findById(anyLong())).willReturn(expected);
//        given(repository.save(any(Warehouse.class))).willReturn(expected.get());
//
//        var actualWarehouse = service.update(warehouseDto.getId(), warehouseDto);
//
//        assertThat(actualWarehouse).isNotEqualTo(Optional.empty());
//        assertThat(actualWarehouse.getId()).isEqualTo(1L);
//        assertThat(actualWarehouse.getName()).isEqualTo(expected.get().getName());
//
//        verify(repository).findById(anyLong());
//        verify(repository).save(any(Warehouse.class));
//    }

    @Test
    void test_getById_should_return() {
        var id = 1L;
        var expected = Optional.of(Warehouse.warehouseBuilder()
                .id(1L)
                .name("Skladi Dushanbe")
                .createdDate(LocalDateTime.now())
                .updatedDate(LocalDateTime.now())
                .build());

        given(repository.findById(anyLong())).willReturn(expected);
        var actual = service.getById(id);

        assertThat(actual).isNotEqualTo(Optional.empty());
        assertThat(actual.get().getId()).isEqualTo(id);
        assertThat(actual.get().getName()).isEqualTo(expected.get().getName());

        verify(repository).findById(1L);
    }

    @Test
    void test_getAll_should_return_allWarehouses() {
        var expected = createPage();

        given(repository.findAll(any(Specification.class), any(Pageable.class))).willReturn(expected);
        var actual = service.getAll(new GetAllRequestParams());

        assertThat(actual.getContent()).isNotEmpty();
        assertThat(actual.getContent()).hasSize(3);
    }

//    @Testcle

    private Page<Warehouse> createPage() {
        var content = List.of(
                Warehouse.warehouseBuilder()
                        .id(1L)
                        .name("Skladi Dushanbe")
                        .createdDate(LocalDateTime.now())
                        .updatedDate(LocalDateTime.now())
                        .build(),
                Warehouse.warehouseBuilder()
                        .id(2L)
                        .name("Skladi Dushanbe2")
                        .createdDate(LocalDateTime.now())
                        .updatedDate(LocalDateTime.now())
                        .build(),
                Warehouse.warehouseBuilder()
                        .id(3L)
                        .name("Skladi Dushanbe3")
                        .createdDate(LocalDateTime.now())
                        .updatedDate(LocalDateTime.now())
                        .build()
        );
        return new PageImpl<>(content, PageRequest.of(1, 10), 3);
    }
}