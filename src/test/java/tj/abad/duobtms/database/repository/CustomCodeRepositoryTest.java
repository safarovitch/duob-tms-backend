//package tj.abad.duobtms.database.repository;
//
//import org.junit.jupiter.api.MethodOrderer;
//import org.junit.jupiter.api.Order;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.TestMethodOrder;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.jpa.domain.Specification;
//import tj.abad.duobtms.database.model.CustomCode;
//import tj.abad.duobtms.database.model.CustomCode_;
//import tj.abad.duobtms.database.model.Product;
//import tj.abad.duobtms.database.model.Unit;
//
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//
//@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
//class CustomCodeRepositoryTest extends AbstractRepositoryTest {
//    @Autowired
//    private CustomCodeRepository repository;
//    @Autowired
//    private TestEntityManager entityManager;
//
//    @Order(0)
//    @Test
//    void test_create() {
//        var prod = entityManager.persist(Product.productBuilder()
//                .name("obivi")
//                .build());
//        var expected = CustomCode.customCodeBuilder()
//                .code("OB-234")
//                .price(96)
//                .baseRate(20)
//                .vat(60)
//                .totalPrice(150)
//                .description("Tamozheni kod dlya Kalish")
//                .unit(Unit.THING)
//                .product(prod)
//                .build();
//        var actual = repository.save(expected);
//
//        assertNotNull(expected);
//        assertThat(actual.getCode()).isEqualTo(expected.getCode());
//        assertThat(actual.getPrice()).isEqualTo(expected.getPrice());
//        assertThat(actual.getBaseRate()).isEqualTo(expected.getBaseRate());
//        assertThat(actual.getTotalPrice()).isEqualTo(expected.getTotalPrice());
//        assertThat(actual.getVat()).isEqualTo(expected.getVat());
//        assertThat(actual.getProduct().getId()).isEqualTo(prod.getId());
//        assertThat(actual.getProduct().getName()).isEqualTo(prod.getName());
//
//    }
//
//    @Order(1)
//    @Test
//    void test_update_by_id() {
//        var prod = entityManager.persist(Product.productBuilder()
//                .name("obivi")
//                .build());
//        var prod2 = entityManager.persist(Product.productBuilder()
//                .name("obivi22")
//                .build());
//        var cl = CustomCode.customCodeBuilder()
//                .code("OB-234")
//                .price(96)
//                .baseRate(20)
//                .vat(60)
//                .totalPrice(150)
//                .description("Tamozheni kod dlya Kalish")
//                .unit(Unit.THING)
//                .product(prod)
//                .build();
//        entityManager.persist(cl);
//        var expected = CustomCode.customCodeBuilder()
//                .code("OB-238")
//                .price(96)
//                .baseRate(28)
//                .vat(60)
//                .totalPrice(150)
//                .description("Tamozheni kod dlya Kalish")
//                .unit(Unit.TON)
//                .product(prod2)
//                .build();
//
//        var cl2 = repository.findById(cl.getId()).get();
//        cl2.setCode(expected.getCode());
//        cl2.setPrice(expected.getPrice());
//        cl2.setBaseRate(expected.getBaseRate());
//        cl2.setProduct(expected.getProduct());
//        cl2.setUnit(expected.getUnit());
//        repository.save(cl2);
//        var actual = repository.findById(cl.getId()).get();
//
//        assertThat(actual.getId()).isEqualTo(cl.getId());
//        assertThat(actual.getCode()).isEqualTo(expected.getCode());
//        assertThat(actual.getPrice()).isEqualTo(expected.getPrice());
//        assertThat(actual.getBaseRate()).isEqualTo(expected.getBaseRate());
//        assertThat(actual.getTotalPrice()).isEqualTo(expected.getTotalPrice());
//        assertThat(actual.getVat()).isEqualTo(expected.getVat());
//        assertThat(actual.getUnit()).isEqualTo(expected.getUnit());
//        assertThat(actual.getProduct().getId()).isEqualTo(prod2.getId());
//        assertThat(actual.getProduct().getName()).isEqualTo(prod2.getName());
//    }
//
//    @Order(2)
//    @Test
//    void test_find_by_id() {
//        var prod = entityManager.persist(Product.productBuilder()
//                .name("obivi")
//                .build());
//        var expected = CustomCode.customCodeBuilder()
//                .code("OB-234")
//                .price(96)
//                .baseRate(20)
//                .vat(60)
//                .totalPrice(150)
//                .description("Tamozheni kod dlya Kalish")
//                .unit(Unit.THING)
//                .product(prod)
//                .build();
//        entityManager.persist(expected);
//        var actual = repository.findById(expected.getId()).get();
//
//        assertThat(actual.getId()).isEqualTo(expected.getId());
//        assertThat(actual.getCode()).isEqualTo(expected.getCode());
//        assertThat(actual.getPrice()).isEqualTo(expected.getPrice());
//        assertThat(actual.getBaseRate()).isEqualTo(expected.getBaseRate());
//        assertThat(actual.getTotalPrice()).isEqualTo(expected.getTotalPrice());
//        assertThat(actual.getVat()).isEqualTo(expected.getVat());
//        assertThat(actual.getProduct().getId()).isEqualTo(prod.getId());
//        assertThat(actual.getProduct().getName()).isEqualTo(prod.getName());
//    }
//
//    @Order(3)
//    @Test
//    void test_findAll() {
//        createPage().getContent().forEach(entityManager::persistAndFlush);
//        var expected = createPage();
//        var actual = repository.findAll((Specification<CustomCode>)
//                        (root, cq, cb) -> cb.like(root.get(CustomCode_.CODE), "%OB%"),
//                PageRequest.of(0, 10));
//
////        assertThat(actual).hasSize(3).containsAll(expected.getContent());
//    }
//
//    @Order(4)
//    @Test
//    void test_delete_by_id() {
//        var prod = entityManager.persist(Product.productBuilder()
//                .name("obivi")
//                .build());
//        var prod2 = entityManager.persist(Product.productBuilder()
//                .name("obivi2")
//                .build());
//        var prod3 = entityManager.persist(Product.productBuilder()
//                .name("obivi3")
//                .build());
//        var cl = CustomCode.customCodeBuilder()
//                .code("OB-230")
//                .price(36)
//                .baseRate(20)
//                .vat(60)
//                .totalPrice(100)
//                .description("Tamozheni kod dlya tyfli")
//                .unit(Unit.THING)
//                .product(prod)
//                .build();
//        entityManager.persistAndFlush(cl);
//        var cl2 = CustomCode.customCodeBuilder()
//                .code("OB-235")
//                .price(100)
//                .baseRate(15)
//                .vat(19)
//                .totalPrice(36)
//                .description("Tamozheni kod dlya krasofky")
//                .unit(Unit.THING)
//                .product(prod2)
//                .build();
//        entityManager.persistAndFlush(cl2);
//        var cl3 = CustomCode.customCodeBuilder()
//                .code("OB-239")
//                .price(96)
//                .baseRate(20)
//                .vat(60)
//                .totalPrice(150)
//                .description("Tamozheni kod dlya obivi")
//                .unit(Unit.THING)
//                .product(prod3)
//                .build();
//        entityManager.persistAndFlush(cl3);
//        repository.deleteById(cl.getId());
//        var actual = repository.findAll();
//        assertThat(actual).hasSize(2).contains(cl2, cl3);
//    }
//
//    private Page<CustomCode> createPage() {
//
//        var content = List.of(
//                CustomCode.customCodeBuilder()
//                        .code("OB-230")
//                        .price(36)
//                        .baseRate(20)
//                        .vat(60)
//                        .totalPrice(100)
//                        .description("Tamozheni kod dlya tyfli")
//                        .unit(Unit.THING)
//                        .build(),
//                CustomCode.customCodeBuilder()
//                        .code("OB-235")
//                        .price(100)
//                        .baseRate(15)
//                        .vat(19)
//                        .totalPrice(36)
//                        .description("Tamozheni kod dlya krasofky")
//                        .unit(Unit.THING)
//                        .build(),
//                CustomCode.customCodeBuilder()
//                        .code("OB-239")
//                        .price(96)
//                        .baseRate(20)
//                        .vat(60)
//                        .totalPrice(150)
//                        .description("Tamozheni kod dlya obivi")
//                        .unit(Unit.THING)
//                        .build());
//        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
//    }
//}