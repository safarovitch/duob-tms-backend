//package tj.abad.duobtms.service.impl;
//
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
//import tj.abad.duobtms.database.model.CustomCode;
//import tj.abad.duobtms.database.model.Product;
//import tj.abad.duobtms.database.model.Unit;
//import tj.abad.duobtms.database.repository.CustomCodeRepository;
//import tj.abad.duobtms.database.repository.ProductRepository;
//import tj.abad.duobtms.dto.CustomCodeDto;
//import tj.abad.duobtms.exception.DuplicateException;
//import tj.abad.duobtms.mapper.CustomCodeMapper;
//import tj.abad.duobtms.mapper.CustomCodeMapperImpl;
//import tj.abad.duobtms.mapper.ProductMapper;
//import tj.abad.duobtms.request.GetAllRequestParams;
//
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.hamcrest.MatcherAssert.assertThat;
//import static org.hamcrest.Matchers.hasSize;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.*;
//
//@ExtendWith(MockitoExtension.class)
//class CustomCodeServiceImplTest {
//
//    private final ProductMapper productMapper = Mappers.getMapper(ProductMapper.class);
//    private final CustomCodeMapper customCodeMapper = new CustomCodeMapperImpl(productMapper);
//
//    private CustomCodeServiceImpl customCodeService;
//
//    @Mock
//    private CustomCodeRepository repository;
//
//    @Mock
//    private ProductRepository productRepository;
//
//    @BeforeEach
//    void setUp() {
//        customCodeService = new CustomCodeServiceImpl(repository, customCodeMapper, productRepository);
//    }
//
//
//    @Test
//    void save() throws DuplicateException {
//        var product = Product.productBuilder().id(1L)
//                .name("Test Product")
//                .build();
//
//        var expected = CustomCode.customCodeBuilder()
//                .id(1L)
//                .code("test01")
//                .price(100)
//                .baseRate(100)
//                .vat(100)
//                .totalRate(200)
//                .description("Test description")
//                .unit(Unit.THING)
//                .product(product)
//                .build();
//        var expectedDto = CustomCodeDto.customCodeDtoBuilder()
//                .code("test01")
//                .price(100)
//                .baseRate(100)
//                .vat(100)
//                .totalRate(200)
//                .description("Test description")
//                .productId(1L)
//                .unit(Unit.THING)
//                .build();
//
//        when(productRepository.getById(1L)).thenReturn(product);
//        when(repository.save(any(CustomCode.class))).thenReturn(expected);
//
//        var actual = customCodeService.save(expectedDto);
//
//        assertThat(actual.getCode()).isEqualTo(expected.getCode());
//
//    }
//
//    @Test
//    void update() throws DuplicateException {
//
//        var product = Product.productBuilder().id(1L)
//                .name("Test Product")
//                .build();
//
//        var expected = CustomCode.customCodeBuilder()
//                .id(1L)
//                .code("test01")
//                .price(100)
//                .baseRate(100)
//                .vat(100)
//                .totalRate(200)
//                .description("Test description")
//                .unit(Unit.THING)
//                .product(product)
//                .build();
//        var expectedDto = CustomCodeDto.customCodeDtoBuilder()
//                .code("test01")
//                .price(100)
//                .baseRate(100)
//                .vat(100)
//                .totalRate(200)
//                .description("Test description")
//                .productId(1L)
//                .unit(Unit.THING)
//                .build();
//
//        when(productRepository.getById(1L)).thenReturn(product);
//        when(repository.save(any(CustomCode.class))).thenReturn(expected);
//
//        var actual = customCodeService.update(expectedDto);
//
//        assertThat(actual.getCode()).isEqualTo(expected.getCode());
//
//    }
//
//    @Test
//    void delete() {
//
//        customCodeService.delete(1L);
//        verify(repository, times(1)).deleteById(1L);
//
//    }
//
//    @Test
//    void getAll() {
//
//        var expected = createPage();
//
//        when(repository.findAll(any(Specification.class), any(Pageable.class))).thenReturn(expected);
//        var actual = customCodeService.getAll(new GetAllRequestParams());
//
//        var a = actual.getContent();
//
//        assertThat(actual.getContent(), hasSize(3));
//
//
//    }
//
//    private Page<CustomCode> createPage() {
//
//        var product = Product.productBuilder().id(1L)
//                .name("Test Product")
//                .build();
//
//        var content = List.of(CustomCode.customCodeBuilder()
//                        .id(1L)
//                        .code("test01")
//                        .price(100)
//                        .baseRate(100)
//                        .vat(100)
//                        .totalRate(200)
//                        .description("Test description")
//                        .unit(Unit.THING)
//                        .product(product)
//                        .build(),
//                CustomCode.customCodeBuilder()
//                        .id(2L)
//                        .code("test02")
//                        .price(100)
//                        .baseRate(100)
//                        .vat(100)
//                        .totalRate(200)
//                        .description("Test description")
//                        .unit(Unit.THING)
//                        .product(product)
//                        .build(),
//                CustomCode.customCodeBuilder()
//                        .id(1L)
//                        .code("test03")
//                        .price(100)
//                        .baseRate(100)
//                        .vat(100)
//                        .totalRate(200)
//                        .description("Test description")
//                        .unit(Unit.THING)
//                        .product(product)
//                        .build());
//        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
//    }
//}