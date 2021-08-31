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
//import tj.abad.duobtms.database.repository.CargoTypeRepository;
//import tj.abad.duobtms.dto.CargoTypeDto;
//import tj.abad.duobtms.exception.ConflictToDeleteException;
//import tj.abad.duobtms.exception.DuplicateException;
//import tj.abad.duobtms.mapper.CargoTypeMapper;
//import tj.abad.duobtms.request.GetAllRequestParams;
//import tj.abad.duobtms.service.CargoTypeService;
//
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//
//
//@ExtendWith(MockitoExtension.class)
//class CargoTypeServiceImplTest {
//
//    private final CargoTypeMapper cargoTypeMapper = Mappers.getMapper(CargoTypeMapper.class);
//    private CargoTypeService cargoTypeService;
//    @Mock
//    private CargoTypeRepository cargoTypeRepository;
//
//    @BeforeEach
//    void setUp() {
//        cargoTypeService = new CargoTypeServiceImpl(cargoTypeRepository, cargoTypeMapper);
//    }
//
//
//    @Test
//    void save() throws DuplicateException {
//
//        CargoType expected = CargoType.cargoTypeBuilder()
//                .name("Test")
//                .manualPrice(false)
//                .negotiatedPrice(false)
//                .calculationRateWeight(true)
//                .discount(false).build();
//        CargoTypeDto expectedDto = CargoTypeDto.cargoTypeBuilder()
//                .name("Test")
//                .manualPrice(false)
//                .negotiatedPrice(false)
//                .calculationRateWeight(true)
//                .discount(false).build();
//
//        when(cargoTypeRepository.save(any(CargoType.class))).thenReturn(expected);
//
//        var actual = cargoTypeService.save(expectedDto);
//
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//    }
//
//    @Test
//    void update() throws DuplicateException {
//
//        CargoType expected = CargoType.cargoTypeBuilder()
//                .name("Test")
//                .manualPrice(false)
//                .negotiatedPrice(false)
//                .calculationRateWeight(true)
//                .discount(false).build();
//        CargoTypeDto expectedDto = CargoTypeDto.cargoTypeBuilder()
//                .name("Test")
//                .manualPrice(false)
//                .negotiatedPrice(false)
//                .calculationRateWeight(true)
//                .discount(false).build();
//
//        when(cargoTypeRepository.save(any(CargoType.class))).thenReturn(expected);
//
//        CargoTypeDto actual = cargoTypeService.update(expectedDto);
//
//        assertThat(expected.getName()).isEqualTo(actual.getName());
//    }
//
////    @Test
////    void delete() throws ConflictToDeleteException {
////
////        cargoTypeService.delete(1L);
////        verify(cargoTypeRepository, times(1)).deleteById(1L);
////    }
//
//    @Test
//    void getAll() {
//
//        var expected = createPage();
//
//        when(cargoTypeRepository.findAll(any(Specification.class), any(Pageable.class))).thenReturn(expected);
//        var actual = cargoTypeService.getAll(new GetAllRequestParams());
//
//        assertThat(actual.getContent()).isNotEmpty();
//        assertThat(actual.getContent()).hasSize(3);
//    }
//
//    @Test
//    void testGetAll() {
//
//        var expected = createPage().getContent();
//
//        when(cargoTypeRepository.findAll()).thenReturn(expected);
//        var actual = cargoTypeService.getAll();
//
//        assertThat(actual).isNotEmpty();
//        assertThat(actual).hasSize(3);
//    }
//
//    private Page<CargoType> createPage() {
//        var content = List.of(CargoType.cargoTypeBuilder()
//                        .name("Test1")
//                        .manualPrice(false)
//                        .negotiatedPrice(false)
//                        .calculationRateWeight(true)
//                        .discount(false).build(),
//                CargoType.cargoTypeBuilder()
//                        .name("Test2")
//                        .manualPrice(false)
//                        .negotiatedPrice(false)
//                        .calculationRateWeight(true)
//                        .discount(false).build(),
//                CargoType.cargoTypeBuilder()
//                        .name("Test3")
//                        .manualPrice(false)
//                        .negotiatedPrice(false)
//                        .calculationRateWeight(true)
//                        .discount(false).build());
//        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
//    }
//}