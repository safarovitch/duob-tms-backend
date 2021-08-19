//package tj.abad.duobtms.database.repository;
//
//import lombok.extern.slf4j.Slf4j;
//import org.junit.jupiter.api.AfterEach;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
//import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
//import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
//import org.springframework.test.annotation.Rollback;
//import tj.abad.duobtms.database.model.Warehouse;
//
//import static org.junit.jupiter.api.Assertions.*;
//@Slf4j
//@DataJpaTest
//@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
//class WarehouseRepositoryTest {
//    @Autowired
//    private TestEntityManager entityManager;
//    @Autowired
//    private WarehouseRepository warehouseRepository;
//    @BeforeEach
//    void setUp() {
//    }
//
//    @AfterEach
//    void tearDown() {
//    }
//
//    @Test
//    @Rollback(value = false)
//    void testCreateWarehouse(){
//
//    }
//}