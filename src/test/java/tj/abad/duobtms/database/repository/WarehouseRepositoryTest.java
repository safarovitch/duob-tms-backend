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
//import tj.abad.duobtms.database.model.Warehouse;
//import tj.abad.duobtms.database.model.Warehouse_;
//
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//
//@TestMethodOrder(OrderAnnotation.class)
//class WarehouseRepositoryTest extends AbstractRepositoryTest {
//    @Autowired
//    private WarehouseRepository repository;
//    @Autowired
//    private TestEntityManager entityManager;
//
//    @Order(0)
//    @Test
//    void test_create() {
//        var actual = Warehouse.warehouseBuilder().name("Skladi Dushanbe").build();
//        var expected = repository.save(actual);
//
//        assertNotNull(expected);
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//    }
//
//    @Order(1)
//    @Test
//    void test_update_by_id() {
//        var w = Warehouse.warehouseBuilder().name("Skladi Chi").build();
//        entityManager.persist(w);
//        var expected = Warehouse.warehouseBuilder().name("Skladi China").build();
//
//        var w2 = repository.findById(w.getId()).get();
//        w2.setName(expected.getName());
//        repository.save(w2);
//        var actual = repository.findById(w.getId()).get();
//
//        assertThat(actual.getId()).isEqualTo(w.getId());
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//        assertThat(actual.getUpdatedDate()).isAfterOrEqualTo(w2.getUpdatedDate());
//    }
//
//    @Order(2)
//    @Test
//    void test_find_by_id() {
//        var expected = Warehouse.warehouseBuilder().name("Skladi Xujand").build();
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
//        var actual = repository.findAll((Specification<Warehouse>)
//                        (root, cq, cb) -> cb.like(root.get(Warehouse_.NAME), "%Skladi%"),
//                PageRequest.of(0, 10));
//
//        assertThat(actual).hasSize(3);
//    }
//
//    @Order(4)
//    @Test
//    void test_delete_by_id() {
//        var w = Warehouse.warehouseBuilder().name("Skladi Chi").build();
//        entityManager.persistAndFlush(w);
//        var w2 = Warehouse.warehouseBuilder().name("Skladi Kurgan").build();
//        entityManager.persistAndFlush(w2);
//        var w3 = Warehouse.warehouseBuilder().name("Skladi Xujand").build();
//        entityManager.persistAndFlush(w3);
//        repository.deleteById(w.getId());
//        var actual = repository.findAll();
//
//        assertThat(actual).hasSize(2).contains(w2, w3);
//    }
//
//    private Page<Warehouse> createPage() {
//        var content = List.of(
//                Warehouse.warehouseBuilder()
//                        .name("Skladi Toshend")
//                        .build(),
//                Warehouse.warehouseBuilder()
//                        .name("Skladi Kulob")
//                        .build(),
//                Warehouse.warehouseBuilder()
//                        .name("Skladi Xorog")
//                        .build());
//        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
//    }
//
//}