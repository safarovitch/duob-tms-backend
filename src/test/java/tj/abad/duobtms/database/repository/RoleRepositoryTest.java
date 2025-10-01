//package tj.abad.duobtms.database.repository;
//
//import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
//import org.junit.jupiter.api.Order;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.TestMethodOrder;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
//import tj.abad.duobtms.database.model.Role;
//
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//
//@TestMethodOrder(OrderAnnotation.class)
//class RoleRepositoryTest extends AbstractRepositoryTest {
//
//    @Autowired
//    private RoleRepository repository;
//    @Autowired
//    private TestEntityManager entityManager;
//
//    @Order(0)
//    @Test
//    void test_create() {
//        var actual = Role.roleBuilder()
//                .name("MANAGER")
//                .description("Employer has manager role")
//                .build();
//        var expected = repository.save(actual);
//
//        assertNotNull(expected);
//        assertThat(actual.getId()).isNotNull();
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//    }
//
//    @Order(1)
//    @Test
//    void test_update_by_id() {
//        var r = Role.roleBuilder()
//                .name("MANAG")
//                .description("Employer has manager role")
//                .build();
//        entityManager.persist(r);
//
//        var expected = Role.roleBuilder()
//                .name("MANAGER")
//                .description("Employer has manager role")
//                .build();
//
//        var r2 = repository.findById(r.getId()).get();
//        r2.setName(expected.getName());
//        r2.setDescription(expected.getDescription());
//        repository.save(r2);
//        var actual = repository.findById(r.getId()).get();
//
//        assertThat(actual.getId()).isEqualTo(r.getId());
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//        assertThat(actual.getUpdatedDate()).isAfterOrEqualTo(r2.getUpdatedDate());
//    }
//
//    @Order(2)
//    @Test
//    void test_find_by_id() {
//        var expected = Role.roleBuilder()
//                .name("WAREHOUSEMAN")
//                .description("Employer has warehouseman role")
//                .build();
//        entityManager.persist(expected);
//        var actual = repository.findById(expected.getId()).get();
//
//        assertThat(actual).isNotNull();
//        assertThat(actual.getId()).isEqualTo(expected.getId());
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//    }
//
//    @Order(3)
//    @Test
//    void test_findAll() {
//        roles().forEach(entityManager::persistAndFlush);
//        var expected = roles();
//        var actual = repository.findAll();
//
//        assertThat(actual).isNotEmpty();
//        assertThat(actual).hasSize(3);
//    }
//
//    @Order(4)
//    @Test
//    void test_delete_by_id() {
//        var r1 = Role.roleBuilder()
//                .name("ADMIN")
//                .description("Employer has full role")
//                .build();
//        entityManager.persistAndFlush(r1);
//        var r2 = Role.roleBuilder()
//                .name("WAREHOUSEMAN")
//                .description("Employer has full role")
//                .build();
//        entityManager.persistAndFlush(r2);
//        var r3 = Role.roleBuilder()
//                .name("CLIENT")
//                .description("Client has less role")
//                .build();
//        entityManager.persistAndFlush(r3);
//        repository.deleteById(r1.getId());
//        var actual = repository.findAll();
//
//        assertThat(actual).hasSize(2).contains(r2, r3);
//    }
//
//    @Order(5)
//    @Test
//    void findAllByIdIn() {
//        var r1 = Role.roleBuilder()
//                .name("ADMIN")
//                .description("Employer has full role")
//                .build();
//        entityManager.persistAndFlush(r1);
//        var r2 = Role.roleBuilder()
//                .name("WAREHOUSEMAN")
//                .description("Employer has full role")
//                .build();
//        entityManager.persistAndFlush(r2);
//        var r3 = Role.roleBuilder()
//                .name("CLIENT")
//                .description("Client has less role")
//                .build();
//        entityManager.persistAndFlush(r3);
//        var actual = repository.findAllByIdIn(List.of(r1.getId(), r2.getId(), r3.getId()));
//
//        assertThat(actual).hasSize(3).contains(r2, r3, r1);
//    }
//
//    private List<Role> roles() {
//        return List.of(
//                Role.roleBuilder()
//                        .name("ADMIN")
//                        .description("Employer has full role")
//                        .build(),
//                Role.roleBuilder()
//                        .name("WAREHOUSEMAN")
//                        .description("Employer has full role")
//                        .build(),
//                Role.roleBuilder()
//                        .name("CLIENT")
//                        .description("Client has less role")
//                        .build()
//        );
//    }
//}