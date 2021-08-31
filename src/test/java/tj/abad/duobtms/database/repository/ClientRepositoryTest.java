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
//import tj.abad.duobtms.database.model.Client;
//import tj.abad.duobtms.database.model.Client_;
//
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//
//@TestMethodOrder(OrderAnnotation.class)
//class ClientRepositoryTest extends AbstractRepositoryTest {
//    @Autowired
//    private ClientRepository repository;
//    @Autowired
//    private TestEntityManager entityManager;
//
//    @Order(0)
//    @Test
//    void test_create() {
//        var actual = Client.clientBuilder()
//                .name("Dilovar Mizrobov")
//                .balance(150_000)
//                .placeNumber(20)
//                .amount(60_000)
//                .birthdate("26-07-1994")
//                .address("Namat Qara 74/5")
//                .phoneNumber("915400323")
//                .username("dilovar")
//                .code("DM-6")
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
//        var c = Client.clientBuilder()
//                .name("Dilovar Mizrobov")
//                .balance(150_000)
//                .placeNumber(20)
//                .amount(60_000)
//                .birthdate("26-07-1994")
//                .address("Namat Qara 74/5")
//                .phoneNumber("915400323")
//                .username("dilovar")
//                .code("DM-6")
//                .build();
//        entityManager.persist(c);
//        var expected = Client.clientBuilder()
//                .name("Dilovar Mizrobov")
//                .balance(250_000)
//                .placeNumber(25)
//                .amount(80_000)
//                .birthdate("26-07-1996")
//                .address("Namat Qara 74/5")
//                .phoneNumber("915400325")
//                .username("dilovar")
//                .code("DM-11")
//                .build();
//        var c2 = repository.findById(c.getId()).get();
//
//        c2.setName(expected.getName());
//        c2.setBalance(expected.getBalance());
//        c2.setPlaceNumber(expected.getPlaceNumber());
//        c2.setAmount(expected.getAmount());
//        c2.setBirthdate(expected.getBirthdate());
//        repository.save(c2);
//        var actual = repository.findById(c.getId()).get();
//
//        assertThat(actual.getId()).isEqualTo(c.getId());
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//        assertThat(actual.getBalance()).isEqualTo(expected.getBalance());
//        assertThat(actual.getPlaceNumber()).isEqualTo(expected.getPlaceNumber());
//        assertThat(actual.getUpdatedDate()).isAfterOrEqualTo(c2.getUpdatedDate());
//    }
//
//    @Order(2)
//    @Test
//    void test_find_by_id() {
//        var expected = Client.clientBuilder()
//                .name("Dilovar Mizrobov")
//                .balance(250_000)
//                .placeNumber(25)
//                .amount(80_000)
//                .birthdate("26-07-1996")
//                .address("Namat Qara 74/5")
//                .phoneNumber("915400325")
//                .username("dilovar")
//                .code("DM-20")
//                .build();
//        entityManager.persist(expected);
//        var actual = repository.findById(expected.getId()).get();
//
//        assertThat(actual.getId()).isEqualTo(expected.getId());
//        assertThat(actual.getName()).isEqualTo(expected.getName());
//        assertThat(actual.getBalance()).isEqualTo(expected.getBalance());
//        assertThat(actual.getPlaceNumber()).isEqualTo(expected.getPlaceNumber());
//        assertThat(actual.getUpdatedDate()).isAfterOrEqualTo(expected.getUpdatedDate());
//    }
//
//    @Order(3)
//    @Test
//    void test_findAll() {
//        createPage().getContent().forEach(entityManager::persist);
//        var expected = createPage();
//        var actual = repository.findAll((Specification<Client>)
//                        (root, cq, cb) -> cb.like(root.get(Client_.NAME), "%Mizrobov%"),
//                PageRequest.of(0, 10));
//
//        assertThat(actual).hasSize(3).containsAll(expected.getContent());
//    }
//
//    @Order(4)
//    @Test
//    void test_delete_by_id() {
//        var c = Client.clientBuilder()
//                .name("Dilovar Mizrobov2")
//                .balance(150_000)
//                .placeNumber(25)
//                .amount(50_000)
//                .birthdate("26-07-1996")
//                .address("Namat Qara 74/5")
//                .phoneNumber("915400325")
//                .username("dilovar2")
//                .code("DM-8")
//                .build();
//        entityManager.persistAndFlush(c);
//        var c2 = Client.clientBuilder()
//                .name("Dilovar Mizrobov")
//                .balance(250_000)
//                .placeNumber(25)
//                .amount(80_000)
//                .birthdate("26-07-1996")
//                .address("Namat Qara 74/5")
//                .phoneNumber("915400325")
//                .username("dilovar")
//                .code("DM-10")
//                .build();
//        entityManager.persistAndFlush(c2);
//        var c3 = Client.clientBuilder()
//                .name("Dilshod Mizrobov")
//                .balance(250_000)
//                .placeNumber(25)
//                .amount(80_000)
//                .birthdate("26-07-1996")
//                .address("Namat Qara 74/5")
//                .phoneNumber("915400325")
//                .username("dilshod")
//                .code("DM-12")
//                .build();
//        entityManager.persistAndFlush(c3);
//        repository.deleteById(c.getId());
//        var actualWarehouse = repository.findAll();
//
//        assertThat(actualWarehouse).hasSize(2).contains(c2, c3);
//    }
//
//    private Page<Client> createPage() {
//        var content = List.of(
//                Client.clientBuilder()
//                        .name("Dilovar Mizrobov2")
//                        .balance(150_000)
//                        .placeNumber(25)
//                        .amount(50_000)
//                        .birthdate("26-07-1996")
//                        .address("Namat Qara 74/5")
//                        .phoneNumber("915400325")
//                        .username("dilovar2")
//                        .code("DM-18")
//                        .build(),
//                Client.clientBuilder()
//                        .name("Dilovar Mizrobov")
//                        .balance(250_000)
//                        .placeNumber(25)
//                        .amount(80_000)
//                        .birthdate("26-07-1996")
//                        .address("Namat Qara 74/5")
//                        .phoneNumber("915400325")
//                        .username("dilovar")
//                        .code("DM-51")
//                        .build(),
//                Client.clientBuilder()
//                        .name("Dilshod Mizrobov")
//                        .balance(250_000)
//                        .placeNumber(25)
//                        .amount(80_000)
//                        .birthdate("26-07-1996")
//                        .address("Namat Qara 74/5")
//                        .phoneNumber("915400325")
//                        .username("dilshod")
//                        .code("DM-33")
//                        .build());
//        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
//    }
//}