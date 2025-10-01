//package tj.abad.duobtms.database.repository;
//
//import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
//import org.junit.jupiter.api.Order;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.TestMethodOrder;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.jpa.domain.Specification;
//import tj.abad.duobtms.database.model.CargoType;
//import tj.abad.duobtms.database.model.CargoType_;
//
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//
//@TestMethodOrder(OrderAnnotation.class)
//class CargoTypeRepositoryTest extends AbstractRepositoryTest {
//    @Autowired
//    private CargoTypeRepository repository;
//    @Autowired
//    private TestEntityManager entityManager;
//
//    @Order(0)
//    @Test
//    void test_create() {
//        var actual = CargoType.cargoTypeBuilder()
//                .name("sborny")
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
//        var c = CargoType.cargoTypeBuilder()
//                .name("karabka")
//                .discount(true)
//                .build();
//        entityManager.persist(c);
//        var expected = CargoType.cargoTypeBuilder()
//                .name("sborny")
//                .discount(false)
//                .build();
//
//        var c2 = repository.findById(c.getId()).get();
//        c2.setName(expected.getName());
//        repository.save(c2);
//        var actual = repository.findById(c.getId()).get();
//
//        assertThat(actual.getId()).isEqualTo(c.getId());
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//        assertThat(actual.getUpdatedDate()).isAfterOrEqualTo(c2.getUpdatedDate());
//    }
//
//    @Order(2)
//    @Test
//    void test_find_by_id() {
//        var expected = CargoType.cargoTypeBuilder()
//                .name("karabka")
//                .discount(true)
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
//    void test_findAllByCriteria() {
//        createPage().getContent().forEach(entityManager::persist);
//        var expectedWarehouse = createPage();
//        var actualWarehouse = repository.findAll((Specification<CargoType>)
//                        (root, cq, cb) -> cb.like(root.get(CargoType_.NAME), "%kara%"),
//                PageRequest.of(0, 10));
//
//        assertThat(actualWarehouse).hasSize(1).contains(expectedWarehouse.getContent()
//                .stream().filter(e -> e.getName().contains("kara")).findFirst().get());
//    }
//
//    @Order(4)
//    @Test
//    void test_findAll() {
//        createPage().getContent().forEach(entityManager::persist);
//        var expected = createPage().getContent();
//        var actual = repository.findAll();
//
//        assertThat(actual).hasSize(3).containsAll(expected);
//    }
//
//    @Order(5)
//    @Test
//    void test_delete_by_id() {
//        repository.deleteAll();
//        var ct = CargoType.cargoTypeBuilder()
//                .name("karabka")
//                .discount(true)
//                .build();
//        entityManager.persistAndFlush(ct);
//        var ct2 = CargoType.cargoTypeBuilder()
//                .name("meshok")
//                .discount(false)
//                .build();
//        entityManager.persistAndFlush(ct2);
//        var ct3 = CargoType.cargoTypeBuilder()
//                .name("sborny")
//                .discount(false)
//                .build();
//        entityManager.persistAndFlush(ct3);
//        repository.deleteById(ct.getId());
//        var actualWarehouse = repository.findAll();
//
//        assertThat(actualWarehouse).hasSize(2).contains(ct2, ct3);
//    }
//
//    private Page<CargoType> createPage() {
//        var content = List.of(
//                CargoType.cargoTypeBuilder()
//                        .name("karabka")
//                        .discount(true)
//                        .build(),
//                CargoType.cargoTypeBuilder()
//                        .name("meshok")
//                        .discount(false)
//                        .build(),
//                CargoType.cargoTypeBuilder()
//                        .name("sborny")
//                        .discount(false)
//                        .build());
//        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
//    }
//}