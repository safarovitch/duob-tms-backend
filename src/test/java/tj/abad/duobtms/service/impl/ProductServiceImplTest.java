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
//import tj.abad.duobtms.database.model.Product;
//import tj.abad.duobtms.database.repository.ProductRepository;
//import tj.abad.duobtms.dto.ProductDto;
//import tj.abad.duobtms.exception.ConflictToDeleteException;
//import tj.abad.duobtms.exception.DuplicateException;
//import tj.abad.duobtms.mapper.ProductMapper;
//import tj.abad.duobtms.request.GetAllRequestParams;
//import tj.abad.duobtms.service.ProductService;
//
//import java.time.LocalDateTime;
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.BDDMockito.given;
//import static org.mockito.Mockito.verify;
//
//@ExtendWith({MockitoExtension.class})
//class ProductServiceImplTest {
//
//    private final ProductMapper mapper = Mappers.getMapper(ProductMapper.class);
//    private ProductService service;
//    @Mock
//    private ProductRepository repository;
//
//    @BeforeEach
//    void setUp() {
//        service = new ProductServiceImpl(mapper, repository);
//    }
//
//    @Test
//    void save() throws DuplicateException {
//        var expected = Product.productBuilder()
//                .id(1L)
//                .name("obyvi")
//                .createdDate(LocalDateTime.now())
//                .updatedDate(LocalDateTime.now())
//                .build();
//        var productDto = ProductDto.productDtoBuilder()
//                .name("obyvi")
//                .build();
//        given(repository.save(any(Product.class))).willReturn(expected);
//        var actual = service.save(productDto);
//        assertThat(actual).isNotNull();
//        assertThat(actual.getId()).isEqualTo(1L);
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//
//        verify(repository).save(any(Product.class));
//
//    }
//
//   /* @Test
//    void update() {
//    }*/
//
////    @Test
////    void delete() throws ConflictToDeleteException {
////        var id = 1L;
////        service.delete(id);
////
////        verify(repository).deleteById(id);
////    }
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
//    @Test
//    void testGetAll() {
//        var expected = createPage().getContent();
//
//        given(repository.findAll()).willReturn(expected);
//        var actual = service.getAll();
//
//        assertThat(actual).isNotEmpty();
//        assertThat(actual).hasSize(3);
//    }
//
//    private Page<Product> createPage() {
//        var content = List.of(
//                Product.productBuilder()
//                        .name("obyvi21")
//                        .build(),
//                Product.productBuilder()
//                        .name("obyvi28")
//                        .build(),
//                Product.productBuilder()
//                        .name("obyvi29")
//                        .build());
//        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
//    }
//}