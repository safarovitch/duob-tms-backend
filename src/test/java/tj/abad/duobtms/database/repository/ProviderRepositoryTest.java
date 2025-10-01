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
//import tj.abad.duobtms.database.model.Provider;
//import tj.abad.duobtms.database.model.Provider_;
//
//import java.util.List;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.junit.jupiter.api.Assertions.assertNotNull;
//
//@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
//class ProviderRepositoryTest extends AbstractRepositoryTest {
//
//    @Autowired
//    private ProviderRepository repository;
//    @Autowired
//    private TestEntityManager entityManager;
//
//    @Test
//    void create() {
//        var actualProvider = Provider.providerBuilder().id(1L)
//                .name("Test")
//                .code("t0001")
//                .address("test01")
//                .phoneNumber("0101").build();
//        var expectedProvider = repository.save(actualProvider);
//        assertNotNull(expectedProvider);
//        assertThat(actualProvider.getName()).isEqualTo(expectedProvider.getName());
//    }
//
//    @Test
//    void update_by_id() {
//        var provider1 = Provider.providerBuilder()
//                .name("Te")
//                .code("t0001")
//                .address("test01")
//                .phoneNumber("0101").build();
//        entityManager.persist(provider1);
//        var expectedProvider = Provider.providerBuilder()
//                .name("Test")
//                .code("t0001")
//                .address("test01")
//                .phoneNumber("0101").build();
//
//        var provider2 = repository.findById(provider1.getId()).get();
//        provider2.setName(expectedProvider.getName());
//        repository.save(provider2);
//        var actualProvider = repository.findById(provider1.getId()).get();
//
//        assertThat(actualProvider.getId()).isEqualTo(provider1.getId());
//        assertThat(actualProvider.getName()).isEqualTo(expectedProvider.getName());
//        assertThat(actualProvider.getUpdatedDate()).isAfterOrEqualTo(provider2.getUpdatedDate());
//    }
//
//    @Test
//    void find_by_id() {
//        var expectedProvider = Provider.providerBuilder()
//                .name("Te")
//                .code("t0001")
//                .address("test01")
//                .phoneNumber("0101").build();
//        entityManager.persist(expectedProvider);
//        var actualProvider = repository.findById(expectedProvider.getId()).get();
//        assertThat(actualProvider.getId()).isEqualTo(expectedProvider.getId());
//        assertThat(actualProvider.getName()).isEqualTo(expectedProvider.getName());
//    }
//
//    @Test
//    void findAll() {
//        repository.deleteAll();
//        createPage().getContent().forEach(entityManager::persist);
//        var expectedProvider = createPage();
//        var actualProvider = repository.findAll((Specification<Provider>)
//                        (root, cq, cb) -> cb.like(root.get(Provider_.NAME), "%est%"),
//                PageRequest.of(0, 10));
//        assertThat(actualProvider).hasSize(3).containsAll(expectedProvider.getContent());
//    }
//
//    @Test
//    void delete_by_id() {
//        repository.deleteAll();
//        var provider1 = Provider.providerBuilder()
//                .name("Test1")
//                .code("t0001")
//                .address("test01")
//                .phoneNumber("0101").build();
//        entityManager.persistAndFlush(provider1);
//        var provider2 = Provider.providerBuilder()
//                .name("Test2")
//                .code("t0002")
//                .address("test02")
//                .phoneNumber("0102").build();
//        entityManager.persistAndFlush(provider2);
//        var provider3 = Provider.providerBuilder()
//                .name("Test3")
//                .code("t0003")
//                .address("test03")
//                .phoneNumber("0103").build();
//        entityManager.persistAndFlush(provider3);
//        repository.deleteById(provider1.getId());
//        var actualProvider = repository.findAll();
//
//        assertThat(actualProvider).hasSize(2).contains(provider2, provider3);
//    }
//
//    private Page<Provider> createPage() {
//        var content = List.of(Provider.providerBuilder()
//                        .name("Test1")
//                        .code("t0001")
//                        .address("test01")
//                        .phoneNumber("0101").build(),
//                Provider.providerBuilder()
//                        .name("Test2")
//                        .code("t0002")
//                        .address("test02")
//                        .phoneNumber("0102").build(),
//                Provider.providerBuilder()
//                        .name("Test3")
//                        .code("t0003")
//                        .address("test03")
//                        .phoneNumber("0103").build());
//        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
//    }
//}