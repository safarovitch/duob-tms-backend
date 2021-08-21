package tj.abad.duobtms.service;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.database.repository.WarehouseRepository;
import tj.abad.duobtms.dto.WarehouseDto;
import tj.abad.duobtms.mapper.WarehouseMapper;
import tj.abad.duobtms.service.impl.WarehouseServiceImpl;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.BDDMockito.given;

@ExtendWith({MockitoExtension.class})
class WarehouseServiceTest {
    @InjectMocks
    private WarehouseServiceImpl service;
    @Mock
    private WarehouseRepository repository;
    @Mock
    private WarehouseMapper mapper;

//    @Test
//    void test_create() {
//        var warehouse = Warehouse.warehouseBuilder().name("Skladi Dushanbe").build();
//        var warehouseDto = WarehouseDto.warehouseDtoBuilder().name("Skladi Dushanbe").build();
//        given(mapper.warehouseDtoToWarehouse(warehouseDto)).willReturn(warehouse);
//        given(repository.save(warehouse)).willReturn(warehouse);
//        given(mapper.warehouseToWarehouseDto(warehouse)).willReturn(warehouseDto);
//        var actualWarehouse = service.create(warehouseDto);
//        Assertions.assertThat(actualWarehouse.getName()).isEqualTo(warehouseDto.getName());
//    }

    @Test
    void test_update() {
    }

    @Test
    void test_getById() {
        var warehouse = Warehouse.warehouseBuilder().id(1L).name("Skladi Dushanbe").build();
        given(mapper.warehouseDtoToWarehouse(any(WarehouseDto.class))).willReturn(warehouse);
        given(repository.getById(anyLong())).willReturn(warehouse);
        var actual = service.getById(1L).get();
        Assertions.assertThat(actual.getName()).isEqualTo(warehouse.getName());
    }

    @Test
    void test_getAll() {
    }

    @Test
    void test_deleteById() {
    }
}