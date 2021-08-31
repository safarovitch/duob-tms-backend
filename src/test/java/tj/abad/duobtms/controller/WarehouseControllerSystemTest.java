//package tj.abad.duobtms.controller;
//
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.web.client.TestRestTemplate;
//import org.springframework.http.HttpStatus;
//import org.springframework.test.context.TestPropertySource;
//import tj.abad.duobtms.TestSecurityConfig;
//import tj.abad.duobtms.dto.WarehouseDto;
//
//import static org.assertj.core.api.Assertions.assertThat;
//
//@SpringBootTest(classes = {TestSecurityConfig.class}, webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
//@TestPropertySource(locations = "classpath:application-test.properties")
//public class WarehouseControllerSystemTest {
//    private final static String URI = "/warehouses";
//    @Autowired
//    private TestRestTemplate restTemplate;
//
//    @Test
//    void getById() throws Exception {
//        var warehouse = WarehouseDto.warehouseDtoBuilder().id(1L).name("Skladi Toshend").build();
//        var result = restTemplate.getForEntity(URI, WarehouseDto.class, 1L);
//        System.out.println(result.getBody().toString());
//        assertThat(result.getStatusCode()).isEqualTo(HttpStatus.OK);
//        assertThat(result.getBody()).isNotNull();
//    }
//
//    @Test
//    void getAll() throws Exception {
//
//    }
//
//}
