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
//import tj.abad.duobtms.database.model.Tariff;
//import tj.abad.duobtms.database.model.Tariff_;
//import tj.abad.duobtms.database.model.Warehouse;
//
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//
//@TestMethodOrder(OrderAnnotation.class)
//class TariffRepositoryTest extends AbstractRepositoryTest {
//    @Autowired
//    private TariffRepository repository;
//    @Autowired
//    private TestEntityManager entityManager;
//
//    @Order(0)
//    @Test
//    void test_create() {
//
//        var actual = Tariff.tariffBuilder()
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
//                .build();
//        var expected = repository.save(actual);
//        assertNotNull(expected);
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//    }
//
//    @Order(1)
//    @Test
//    void test_update_by_id() {
//        var emp = Tariff.tariffBuilder()
//                .name("Test11111")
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
//                .warehouse(Warehouse.warehouseBuilder().name("Juybodom").build())
//                .cargoType(CargoType.cargoTypeBuilder().name("CargoTest").build()).build();
//        entityManager.persist(emp);
//
//        var expected = Tariff.tariffBuilder()
//                .name("Test")
//                .description("Test description")
//                .cubedPrice(1500)
//                .kgNegotiatedPrice(100)
//                .kgPrice(200)
//                .bottomMassInCube(300)
//                .middleDiscount(400)
//                .kgNormInCube(500)
//                .maxRoadMassInCube(600)
//                .maxRoadCube(300)
//                .maxRoadMass(500)
//                .warehouse(Warehouse.warehouseBuilder().name("Juybodom").build())
//                .cargoType(CargoType.cargoTypeBuilder().name("CargoTest").build()).build();
//        var emp2 = repository.getById(emp.getId());
//
//        emp2.setName(expected.getName());
//        emp2.setCubedPrice(expected.getCubedPrice());
//        repository.save(emp2);
//        var actual = repository.findById(emp.getId()).get();
//
//        assertThat(actual.getId()).isEqualTo(emp.getId());
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//        assertThat(actual.getCubedPrice()).isEqualTo(expected.getCubedPrice());
//        assertThat(actual.getUpdatedDate()).isAfterOrEqualTo(emp2.getUpdatedDate());
//    }
//
//    @Order(2)
//    @Test
//    void test_find_by_id() {
//        var expected = Tariff.tariffBuilder()
//                .name("Test11111")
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
//                .warehouse(Warehouse.warehouseBuilder().name("Juybodom").build())
//                .cargoType(CargoType.cargoTypeBuilder().name("CargoTest").build())
//                .build();
//        entityManager.persist(expected);
//        var actual = repository.findById(expected.getId()).get();
//
//        assertThat(actual.getId()).isEqualTo(expected.getId());
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//        assertThat(actual.getCubedPrice()).isEqualTo(expected.getCubedPrice());
//
//    }
//
//    @Order(3)
//    @Test
//    void test_findAll() {
//        createPage().getContent().forEach(entityManager::persist);
//        var expected = createPage();
//        var actual = repository.findAll((Specification<Tariff>)
//                        (root, cq, cb) -> cb.like(root.get(Tariff_.NAME), "%Tes%"),
//                PageRequest.of(0, 10));
//
//        assertThat(actual).hasSize(3).containsAll(expected.getContent());
//    }
//
//    @Order(4)
//    @Test
//    void test_delete_by_id() {
//        var tf = Tariff.tariffBuilder()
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
//                .build();
//        entityManager.persistAndFlush(tf);
//        var tf2 = Tariff.tariffBuilder()
//                .name("Test2")
//                .description("Test2 description")
//                .cubedPrice(1500)
//                .kgNegotiatedPrice(100)
//                .kgPrice(200)
//                .bottomMassInCube(300)
//                .middleDiscount(400)
//                .kgNormInCube(500)
//                .maxRoadMassInCube(600)
//                .maxRoadCube(300)
//                .maxRoadMass(500)
//                .build();
//        entityManager.persistAndFlush(tf2);
//        var tf3 = Tariff.tariffBuilder()
//                .name("Test3")
//                .description("Test3 description")
//                .cubedPrice(1800)
//                .kgNegotiatedPrice(200)
//                .kgPrice(300)
//                .bottomMassInCube(300)
//                .middleDiscount(400)
//                .kgNormInCube(500)
//                .maxRoadMassInCube(600)
//                .maxRoadCube(300)
//                .maxRoadMass(500)
//                .build();
//        entityManager.persistAndFlush(tf3);
//        repository.deleteById(tf.getId());
//        var actualWarehouse = repository.findAll();
//
//        assertThat(actualWarehouse).hasSize(2).contains(tf2, tf3);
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