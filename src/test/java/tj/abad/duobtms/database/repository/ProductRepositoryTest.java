//package tj.abad.duobtms.database.repository;
//
//import org.junit.jupiter.api.MethodOrderer;
//import org.junit.jupiter.api.Order;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.TestMethodOrder;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
//import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.jpa.domain.Specification;
//import tj.abad.duobtms.database.model.Product;
//import tj.abad.duobtms.database.model.Product_;
//
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
//class ProductRepositoryTest extends AbstractRepositoryTest {
//    @Autowired
//    private ProductRepository repository;
//    @Autowired
//    private TestEntityManager entityManager;
//
//    @Order(0)
//    @Test
//    void test_create() {
//        var actual = Product.productBuilder()
//                .name("obyvi")
//                .build();
//        var expected = repository.save(actual);
//
//        assertNotNull(expected);
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//    }
//
//    @Order(1)
//    @Test
//    void test_update_by_id() {
//        var p = Product.productBuilder()
//                .name("obivi")
//                .build();
//        entityManager.persist(p);
//        var expected = Product.productBuilder()
//                .name("obyvi")
//                .build();
//
//        var p2 = repository.findById(p.getId()).get();
//        p2.setName(expected.getName());
//        repository.save(p2);
//        var actual = repository.findById(p.getId()).get();
//
//        assertThat(actual.getId()).isEqualTo(p.getId());
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//        assertThat(actual.getUpdatedDate()).isAfterOrEqualTo(p2.getUpdatedDate());
//    }
//
//    @Order(2)
//    @Test
//    void test_find_by_id() {
//        var expected = Product.productBuilder()
//                .name("obivi")
//                .build();
//        entityManager.persist(expected);
//        var actual = repository.findById(expected.getId()).get();
//
//        assertThat(actual.getId()).isEqualTo(expected.getId());
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//    }
//
//    @Order(3)
//    @Test
//    void test_findAll() {
//        createPage().getContent().forEach(entityManager::persist);
//        var expected = createPage();
//        var actual = repository.findAll((Specification<Product>)
//                        (root, cq, cb) -> cb.like(root.get(Product_.NAME), "%oby%"),
//                PageRequest.of(0, 10));
//
//        assertThat(actual).hasSize(3).containsAll(expected.getContent());
//    }
//
//    @Order(4)
//    @Test
//    void test_delete_by_id() {
//        var p = Product.productBuilder()
//                .name("obyvi22")
//                .build();
//        entityManager.persistAndFlush(p);
//        var p2 = Product.productBuilder()
//                .name("obyvi23")
//                .build();
//        entityManager.persistAndFlush(p2);
//        var p3 = Product.productBuilder()
//                .name("obyvi24")
//                .build();
//        entityManager.persistAndFlush(p3);
//        repository.deleteById(p.getId());
//        var actual = repository.findAll();
//
//        assertThat(actual).hasSize(2).contains(p2, p3);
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
//
//}