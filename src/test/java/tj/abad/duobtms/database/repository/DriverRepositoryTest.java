//package tj.abad.duobtms.database.repository;
//
//import org.junit.jupiter.api.MethodOrderer;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.TestMethodOrder;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.data.jpa.domain.Specification;
//import tj.abad.duobtms.database.model.Driver;
//import tj.abad.duobtms.database.model.Provider_;
//
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//
//@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
//class DriverRepositoryTest extends AbstractRepositoryTest {
//
//    @Autowired
//    private DriverRepository repository;
//
//    @Autowired
//    private TestEntityManager entityManager;
//
//    @Test
//    void create() {
//        var actualDriver = Driver.driverBuilder().id(1L)
//                .name("Test")
//                .address("test01")
//                .phoneNumber("0101").build();
//
//        var expectedProvider = repository.save(actualDriver);
//
//        assertNotNull(expectedProvider);
//        assertThat(actualDriver.getName()).isEqualTo(expectedProvider.getName());
//    }
//
//    @Test
//    void update_by_id() {
//        var actualDriver = Driver.driverBuilder()
//                .name("Te")
//                .address("test01")
//                .phoneNumber("0101").build();
//
//        entityManager.persist(actualDriver);
//
//        var expectedDriver = Driver.driverBuilder()
//                .name("Test")
//                .address("test01")
//                .phoneNumber("0101").build();
//
//        var actualDriver1 = repository.findById(actualDriver.getId()).get();
//        actualDriver1.setName(expectedDriver.getName());
//
//        repository.save(actualDriver1);
//
//        var actualProvider = repository.findById(actualDriver.getId()).get();
//
//        assertThat(actualProvider.getId()).isEqualTo(actualDriver.getId());
//        assertThat(actualProvider.getName()).isEqualTo(expectedDriver.getName());
//        assertThat(actualProvider.getUpdatedDate()).isAfterOrEqualTo(actualDriver1.getUpdatedDate());
//    }
//
//
//    @Test
//    void find_by_id() {
//        var expectedDriver = Driver.driverBuilder()
//                .name("Te")
//                .address("test01")
//                .phoneNumber("0101").build();
//
//        entityManager.persist(expectedDriver);
//
//        var actualDriver = repository.findById(expectedDriver.getId()).get();
//
//        assertThat(actualDriver.getId()).isEqualTo(expectedDriver.getId());
//        assertThat(actualDriver.getName()).isEqualTo(expectedDriver.getName());
//    }
//
//    @Test
//    void delete_by_id() {
//        repository.deleteAll();
//
//        var driver1 = Driver.driverBuilder()
//                .name("Test1")
//                .address("test01")
//                .phoneNumber("0101").build();
//
//        entityManager.persistAndFlush(driver1);
//
//        var driver2 = Driver.driverBuilder()
//                .name("Test2")
//                .address("test02")
//                .phoneNumber("0102").build();
//
//        entityManager.persistAndFlush(driver2);
//
//        var driver3 = Driver.driverBuilder()
//                .name("Test3")
//                .address("test03")
//                .phoneNumber("0103").build();
//
//        entityManager.persistAndFlush(driver3);
//
//        repository.deleteById(driver1.getId());
//
//        var actualProvider = repository.findAll();
//
//        assertThat(actualProvider).hasSize(2).contains(driver2, driver3);
//    }
//
//
//    @Test
//    void findAll() {
//        repository.deleteAll();
//
//        createPage().getContent().forEach(entityManager::persist);
//
//        var expectedDriver = createPage();
//        var actualDriver = repository.findAll((Specification<Driver>)
//                        (root, cq, cb) -> cb.like(root.get(Provider_.NAME), "%est%"),
//                PageRequest.of(0, 10));
//
//        assertThat(actualDriver).hasSize(3).containsAll(expectedDriver.getContent());
//    }
//
//    private Page<Driver> createPage() {
//        var content = List.of(Driver.driverBuilder()
//                        .name("Test1")
//                        .address("test01")
//                        .phoneNumber("0101").build(),
//                Driver.driverBuilder()
//                        .name("Test2")
//                        .address("test02")
//                        .phoneNumber("0102").build(),
//                Driver.driverBuilder()
//                        .name("Test3")
//                        .address("test03")
//                        .phoneNumber("0103").build());
//        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
//    }
//}