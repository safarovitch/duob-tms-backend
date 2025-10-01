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
//import tj.abad.duobtms.database.model.Employee;
//import tj.abad.duobtms.database.model.Employee_;
//import tj.abad.duobtms.database.model.Role;
//
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//
//@TestMethodOrder(OrderAnnotation.class)
//class EmployeeRepositoryTest extends AbstractRepositoryTest {
//    @Autowired
//    private EmployeeRepository repository;
//    @Autowired
//    private TestEntityManager entityManager;
//
//    @Order(0)
//    @Test
//    void test_create() {
//        var actual = Employee.employeeBuilder()
//                .name("Dilovar Mizrobov")
//                .birthdate("26-07-1994")
//                .address("Namat Qara 74/5")
//                .phoneNumber("915400323")
//                .username("dilovar")
//                .code("DM-6")
//                .build();
//        actual.addRole(Role.roleBuilder().name("MANAGER").description("Full role").build());
//        actual.addRole(Role.roleBuilder().name("WAREHOUSEMAN").description("Part role").build());
//        var expected = repository.save(actual);
//        assertNotNull(expected);
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//        assertThat(actual.getBirthdate()).isEqualTo(expected.getBirthdate());
//        assertThat(actual.getAddress()).isEqualTo(expected.getAddress());
//        assertThat(actual.getPhoneNumber()).isEqualTo(expected.getPhoneNumber());
//        assertThat(actual.getUsername()).isEqualTo(expected.getUsername());
//        assertThat(actual.getCode()).isEqualTo(expected.getCode());
//        assertThat(actual.getRoles()).contains(expected.getRoles().toArray(new Role[0]));
//    }
//
//    @Order(1)
//    @Test
//    void test_update_by_id() {
//        var emp = Employee.employeeBuilder()
//                .name("Dilo Mizrobov")
//                .birthdate("26-07-1994")
//                .address("Namat Qara 74/5")
//                .phoneNumber("915400325")
//                .username("dilo")
//                .code("DM-7")
//                .build();
//        emp.addRole(Role.roleBuilder().name("MANAG").description("Full role").build());
//        emp.addRole(Role.roleBuilder().name("WAREHOU").description("Part role").build());
//        entityManager.persist(emp);
//
//        var expected = Employee.employeeBuilder()
//                .name("Dilovar Mizrobov")
//                .birthdate("26-07-1994")
//                .address("Namat Qara 74/5")
//                .phoneNumber("915400323")
//                .username("dilovar")
//                .code("DM-100")
//                .build();
//        expected.addRole(Role.roleBuilder().name("MANAGER").description("Full role").build());
//        expected.addRole(Role.roleBuilder().name("WAREHOUSEMAN").description("Part role").build());
//        var emp2 = repository.getById(emp.getId());
//
//        emp2.setName(expected.getName());
//        emp2.setBirthdate(expected.getBirthdate());
//        emp2.setAddress(expected.getAddress());
//        emp2.setPhoneNumber(expected.getPhoneNumber());
//        emp2.setUsername(expected.getUsername());
//        emp2.setCode(expected.getCode());
//        emp2.setRoles(expected.getRoles());
//        repository.save(emp2);
//        var actual = repository.findById(emp.getId()).get();
//
//        assertThat(actual.getId()).isEqualTo(emp.getId());
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//        assertThat(actual.getBirthdate()).isEqualTo(expected.getBirthdate());
//        assertThat(actual.getAddress()).isEqualTo(expected.getAddress());
//        assertThat(actual.getPhoneNumber()).isEqualTo(expected.getPhoneNumber());
//        assertThat(actual.getUsername()).isEqualTo(expected.getUsername());
//        assertThat(actual.getCode()).isEqualTo(expected.getCode());
//        assertThat(actual.getRoles()).contains(expected.getRoles().toArray(new Role[0]));
//        assertThat(actual.getUpdatedDate()).isAfterOrEqualTo(emp2.getUpdatedDate());
//    }
//
//    @Order(2)
//    @Test
//    void test_find_by_id() {
//        var expected = Employee.employeeBuilder()
//                .name("Dilovar Mizrobov")
//                .birthdate("26-07-1994")
//                .address("Namat Qara 74/5")
//                .phoneNumber("915400323")
//                .username("dilovar")
//                .code("DM-6")
//                .build();
//        expected.addRole(Role.roleBuilder().name("MANAGER").description("Full role").build());
//        expected.addRole(Role.roleBuilder().name("WAREHOUSEMAN").description("Part role").build());
//
//        entityManager.persist(expected);
//        var actual = repository.findById(expected.getId()).get();
//
//        assertThat(actual.getId()).isEqualTo(expected.getId());
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//        assertThat(actual.getBirthdate()).isEqualTo(expected.getBirthdate());
//        assertThat(actual.getAddress()).isEqualTo(expected.getAddress());
//        assertThat(actual.getPhoneNumber()).isEqualTo(expected.getPhoneNumber());
//        assertThat(actual.getUsername()).isEqualTo(expected.getUsername());
//        assertThat(actual.getCode()).isEqualTo(expected.getCode());
//        assertThat(actual.getRoles()).contains(expected.getRoles().toArray(new Role[0]));
//    }
//
//    @Order(3)
//    @Test
//    void test_findAll() {
//        createPage().getContent().forEach(entityManager::persist);
//        var expected = createPage();
//        var actual = repository.findAll((Specification<Employee>)
//                        (root, cq, cb) -> cb.like(root.get(Employee_.NAME), "%Mizr%"),
//                PageRequest.of(0, 10));
//
//        assertThat(actual).hasSize(3).containsAll(expected.getContent());
//    }
//
//    @Order(4)
//    @Test
//    void test_delete_by_id() {
//        var emp = Employee.employeeBuilder()
//                .name("Ali Mizrobov")
//                .birthdate("26-07-1996")
//                .address("Namat Qara 74/5")
//                .phoneNumber("915400326")
//                .username("ali")
//                .code("DM-9")
//                .build();
//        entityManager.persistAndFlush(emp);
//        var emp2 = Employee.employeeBuilder()
//                .name("Dilshod Mizrobov")
//                .birthdate("26-07-1994")
//                .address("Namat Qara 74/5")
//                .phoneNumber("915400325")
//                .username("dilshod")
//                .code("DM-10")
//                .build();
//        entityManager.persistAndFlush(emp2);
//        var emp3 = Employee.employeeBuilder()
//                .name("Dilovar Mizrobov")
//                .birthdate("26-07-1994")
//                .address("Namat Qara 74/5")
//                .phoneNumber("915400323")
//                .username("dilovar")
//                .code("DM-6")
//                .build();
//        entityManager.persistAndFlush(emp3);
//        repository.deleteById(emp.getId());
//        var actualWarehouse = repository.findAll();
//
//        assertThat(actualWarehouse).hasSize(2).contains(emp2, emp3);
//    }
//
//    private Page<Employee> createPage() {
//        var content = List.of(
//                Employee.employeeBuilder()
//                        .name("Dilovar Mizrobov")
//                        .birthdate("26-07-1996")
//                        .address("Namat Qara 74/5")
//                        .phoneNumber("915400326")
//                        .username("dilovar")
//                        .code("DM-6")
//                        .build(),
//                Employee.employeeBuilder()
//                        .name("Dilshod Mizrobov")
//                        .birthdate("26-07-1994")
//                        .address("Namat Qara 74/5")
//                        .phoneNumber("915400325")
//                        .username("dilshod")
//                        .code("DM-10")
//                        .build(),
//                Employee.employeeBuilder()
//                        .name("Alijon Mizrobov")
//                        .birthdate("26-07-1996")
//                        .address("Namat Qara 74/5")
//                        .phoneNumber("915400329")
//                        .username("ali")
//                        .code("AA-6")
//                        .build());
//        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
//    }
//}