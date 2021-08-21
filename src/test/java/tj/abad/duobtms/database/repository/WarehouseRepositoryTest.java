package tj.abad.duobtms.database.repository;

import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.test.annotation.Rollback;
import tj.abad.duobtms.database.model.Warehouse;
import tj.abad.duobtms.database.model.Warehouse_;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@TestMethodOrder(OrderAnnotation.class)
class WarehouseRepositoryTest extends AbstractRepositoryTest {
    @Autowired
    private WarehouseRepository repository;
    @Autowired
    private TestEntityManager entityManager;

    @Test
    @Rollback(value = false)
    void test_create() {
        var actualWarehouse = Warehouse.warehouseBuilder().name("Skladi Dushanbe").build();
        var expectedWarehouse = repository.save(actualWarehouse);
        assertNotNull(expectedWarehouse);
        assertThat(actualWarehouse.getName()).isEqualTo(expectedWarehouse.getName());
    }

    @Test
    @Rollback(value = false)
    void test_update_by_id() {
        var w = Warehouse.warehouseBuilder().name("Skladi Chi").build();
        entityManager.persist(w);
        var expectedWarehouse = Warehouse.warehouseBuilder().name("Skladi China").build();

        var w2 = repository.findById(w.getId()).get();
        w2.setName(expectedWarehouse.getName());
        repository.save(w2);
        var actualWarehouse = repository.findById(w.getId()).get();

        assertThat(actualWarehouse.getId()).isEqualTo(w.getId());
        assertThat(actualWarehouse.getName()).isEqualTo(expectedWarehouse.getName());
        assertThat(actualWarehouse.getUpdatedDate()).isAfterOrEqualTo(w2.getUpdatedDate());
    }

    @Test
    void test_find_by_id() {
        var expectedWarehouse = Warehouse.warehouseBuilder().name("Skladi Xujand").build();
        entityManager.persist(expectedWarehouse);
        var actualWarehouse = repository.findById(expectedWarehouse.getId()).get();
        assertThat(actualWarehouse.getId()).isEqualTo(expectedWarehouse.getId());
        assertThat(actualWarehouse.getName()).isEqualTo(expectedWarehouse.getName());
    }

    @Test
    void test_findAll() {
        createPage().getContent().forEach(entityManager::persist);
        var expectedWarehouse = createPage();
        var actualWarehouse = repository.findAll((Specification<Warehouse>)
                        (root, cq, cb) -> cb.like(root.get(Warehouse_.NAME), "%Skladi%"),
                PageRequest.of(0, 10));
        assertThat(actualWarehouse).hasSize(3).containsAll(expectedWarehouse.getContent());
    }

    @Test
    void test_delete_by_id() {
        repository.deleteAll();
        var w = Warehouse.warehouseBuilder().name("Skladi Chi").build();
        entityManager.persistAndFlush(w);
        var w2 = Warehouse.warehouseBuilder().name("Skladi Kurgan").build();
        entityManager.persistAndFlush(w2);
        var w3 = Warehouse.warehouseBuilder().name("Skladi Xujand").build();
        entityManager.persistAndFlush(w3);
        repository.deleteById(w.getId());
        var actualWarehouse = repository.findAll();

        assertThat(actualWarehouse).hasSize(2).contains(w2, w3);
    }


    private Page<Warehouse> createPage() {
        var content = List.of(Warehouse.warehouseBuilder().name("Skladi Toshend").build(),
                Warehouse.warehouseBuilder().name("Skladi Kulob").build(),
                Warehouse.warehouseBuilder().name("Skladi Xorog").build());
        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
    }

}