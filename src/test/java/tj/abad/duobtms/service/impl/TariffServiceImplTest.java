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
//import tj.abad.duobtms.database.model.CargoType;
//import tj.abad.duobtms.database.model.Tariff;
//import tj.abad.duobtms.database.model.Warehouse;
//import tj.abad.duobtms.database.repository.CargoTypeRepository;
//import tj.abad.duobtms.database.repository.TariffRepository;
//import tj.abad.duobtms.database.repository.WarehouseRepository;
//import tj.abad.duobtms.dto.TariffDto;
//import tj.abad.duobtms.exception.ConflictToDeleteException;
//import tj.abad.duobtms.exception.DuplicateException;
//import tj.abad.duobtms.mapper.CargoTypeMapper;
//import tj.abad.duobtms.mapper.TariffMapper;
//import tj.abad.duobtms.mapper.TariffMapperImpl;
//import tj.abad.duobtms.mapper.WarehouseMapper;
//import tj.abad.duobtms.request.GetAllRequestParams;
//import tj.abad.duobtms.service.TariffService;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.anyLong;
//import static org.mockito.BDDMockito.given;
//import static org.mockito.Mockito.times;
//import static org.mockito.Mockito.verify;
//
//@ExtendWith({MockitoExtension.class})
//class TariffServiceImplTest {
//    private final WarehouseMapper warehouseMapper = Mappers.getMapper(WarehouseMapper.class);
//    private final CargoTypeMapper cargoTypeMapper = Mappers.getMapper(CargoTypeMapper.class);
//    private final TariffMapper mapper = new TariffMapperImpl(warehouseMapper, cargoTypeMapper);
//    private TariffService service;
//    @Mock
//    private TariffRepository repository;
//    @Mock
//    private WarehouseRepository warehouseRepository;
//    @Mock
//    private CargoTypeRepository cargoTypeRepository;
//
//    @BeforeEach
//    void setUp() {
//        service = new TariffServiceImpl(repository, mapper, warehouseRepository, cargoTypeRepository);
//    }
//
//    @Test
//    void save() throws DuplicateException {
//        var tariff = Tariff.tariffBuilder()
//                .id(1L)
//                .name("Test")
//                .description("Test description")
//                .cubedPrice(1000)
//                .kgNegotiatedPrice(100)
//                .kgPrice(200)
//                .bottomMassInCube(300)
//                .middleDiscount(400)
//                .kgNormInCube(500)
//                .maxRoadMassInCube(600)
//                .maxRoadCube(300)
//                .maxRoadMass(500)
//                .createdDate(LocalDateTime.now())
//                .updatedDate(LocalDateTime.now())
//                .build();
//        var tariffDto = TariffDto.tariffDtoBuilder()
//                .name("Test")
//                .description("Test description")
//                .cubedPrice(1000)
//                .kgNegotiatedPrice(100)
//                .kgPrice(200)
//                .bottomMassInCube(300)
//                .middleDiscount(400)
//                .kgNormInCube(500)
//                .maxRoadMassInCube(600)
//                .maxRoadCube(300)
//                .maxRoadMass(500)
//                .warehouseId(1L)
//                .cargoTypeId(1L)
//                .build();
//        var warehouse = Warehouse.warehouseBuilder()
//                .id(1L)
//                .name("Skladi Dushanbe")
//                .createdDate(LocalDateTime.now())
//                .updatedDate(LocalDateTime.now())
//                .build();
//        var cargoType = CargoType.cargoTypeBuilder()
//                .id(1L)
//                .name("karobka")
//                .createdDate(LocalDateTime.now())
//                .updatedDate(LocalDateTime.now())
//                .build();
//        given(warehouseRepository.getById(anyLong())).willReturn(warehouse);
//        given(cargoTypeRepository.getById(anyLong())).willReturn(cargoType);
//        given(repository.save(any(Tariff.class))).willReturn(tariff);
//        var actual = service.save(tariffDto);
//
//        assertThat(actual).isNotNull();
//        assertThat(actual.getId()).isEqualTo(1L);
//        assertThat(actual.getName()).isEqualTo(tariffDto.getName());
//
//        verify(warehouseRepository, times(1)).getById(anyLong());
//        verify(cargoTypeRepository, times(1)).getById(anyLong());
//        verify(repository, times(1)).save(any(Tariff.class));
//
//    }
//
//    /*@Test
//    void update() {
//        var tariff = Tariff.tariffBuilder()
//                .id(1L)
//                .name("Test")
//                .description("Test description")
//                .cubedPrice(1000)
//                .kgNegotiatedPrice(100)
//                .kgPrice(200)
//                .bottomMassInCube(300)
//                .middleDiscount(400)
//                .kgNormInCube(500)
//                .maxRoadMassInCube(600)
//                .maxRoadCube(300)
//                .maxRoadMass(500)
//                .updatedDate(LocalDateTime.now())
//                .build();
//        var tariffDto = TariffDto.tariffDtoBuilder()
//                .id(1L)
//                .name("Test")
//                .description("Test description")
//                .cubedPrice(1000)
//                .kgNegotiatedPrice(100)
//                .kgPrice(200)
//                .bottomMassInCube(300)
//                .middleDiscount(400)
//                .kgNormInCube(500)
//                .maxRoadMassInCube(600)
//                .maxRoadCube(300)
//                .maxRoadMass(500)
//                .warehouseId(1L)
//                .cargoTypeId(1L)
//                .build();
//        var warehouse = Warehouse.warehouseBuilder()
//                .id(1L)
//                .name("Skladi Dushanbe")
//                .createdDate(LocalDateTime.now())
//                .updatedDate(LocalDateTime.now())
//                .build();
//        var cargoType = CargoType.cargoTypeBuilder()
//                .id(1L)
//                .name("karobka")
//                .createdDate(LocalDateTime.now())
//                .updatedDate(LocalDateTime.now())
//                .build();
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
//    }*/
//
//    @Test
//    void delete() throws ConflictToDeleteException {
//        var id = 1L;
//        service.delete(id);
//        verify(repository).deleteById(id);
//    }
//
//    @Test
//    void getAll() {
//        var expected = createPage();
//
//        given(repository.findAll(any(Specification.class), any(Pageable.class))).willReturn(expected);
//        var actual = service.getAll(new GetAllRequestParams());
//
//        assertThat(actual.getContent()).isNotEmpty();
//        assertThat(actual.getContent()).hasSize(3);
//    }
//
//    private Page<Tariff> createPage() {
//        var content = List.of(
//                Tariff.tariffBuilder()
//                        .name("Test")
//                        .description("Test description")
//                        .cubedPrice(1000)
//                        .kgNegotiatedPrice(100)
//                        .kgPrice(200)
//                        .bottomMassInCube(300)
//                        .middleDiscount(400)
//                        .kgNormInCube(500)
//                        .maxRoadMassInCube(600)
//                        .maxRoadCube(300)
//                        .maxRoadMass(500)
//                        .build(),
//                Tariff.tariffBuilder()
//                        .name("Test2")
//                        .description("Test2 description")
//                        .cubedPrice(1500)
//                        .kgNegotiatedPrice(100)
//                        .kgPrice(200)
//                        .bottomMassInCube(300)
//                        .middleDiscount(400)
//                        .kgNormInCube(500)
//                        .maxRoadMassInCube(600)
//                        .maxRoadCube(300)
//                        .maxRoadMass(500)
//                        .build(),
//                Tariff.tariffBuilder()
//                        .name("Test3")
//                        .description("Test3 description")
//                        .cubedPrice(1800)
//                        .kgNegotiatedPrice(200)
//                        .kgPrice(300)
//                        .bottomMassInCube(300)
//                        .middleDiscount(400)
//                        .kgNormInCube(500)
//                        .maxRoadMassInCube(600)
//                        .maxRoadCube(300)
//                        .maxRoadMass(500)
//                        .build());
//        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
//    }
//}