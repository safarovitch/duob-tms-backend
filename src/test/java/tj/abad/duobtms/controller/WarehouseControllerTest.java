//package tj.abad.duobtms.controller;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
//import org.springframework.boot.autoconfigure.security.servlet.SecurityFilterAutoConfiguration;
//import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.context.annotation.ComponentScan;
//import org.springframework.context.annotation.FilterType;
//import org.springframework.data.domain.Page;
//import org.springframework.data.domain.PageImpl;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.http.MediaType;
//import org.springframework.security.config.annotation.web.WebSecurityConfigurer;
//import org.springframework.test.web.servlet.MockMvc;
//import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
//import tj.abad.duobtms.dto.WarehouseDto;
//import tj.abad.duobtms.request.GetAllRequestParams;
//import tj.abad.duobtms.security.JwtRequestFilter;
//import tj.abad.duobtms.service.WarehouseService;
//
//import java.time.LocalDateTime;
//import java.util.List;
//import java.util.Optional;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.anyLong;
//import static org.mockito.BDDMockito.given;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@WebMvcTest(value = WarehouseController.class, excludeFilters = {@ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE,
//        value = {JwtRequestFilter.class, WebSecurityConfigurer.class})},
//        excludeAutoConfiguration = {SecurityAutoConfiguration.class, SecurityFilterAutoConfiguration.class})
//@AutoConfigureMockMvc(addFilters = false)
//class WarehouseControllerTest {
//
//    private final static String URI = "/warehouses";
//    @MockBean
//    private WarehouseService warehouseService;
//    @Autowired
//    private MockMvc mockMvc;
//    @Autowired
//    private ObjectMapper mapper;
//
//    @BeforeEach
//    void setUp() {
//    }
//
//    @Test
//    void getAll() throws Exception {
//        var params = new GetAllRequestParams();
//        params.setSearch("Kulob");
//        given(warehouseService.getAll(params)).willReturn(createPage());
//        mockMvc.perform(get(URI).queryParam("search", "Kulob")
//                .contentType(MediaType.APPLICATION_JSON_VALUE))
//                .andDo(print())
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.content[*].id").isNotEmpty());
//    }
//
//    @Test
//    void getById() throws Exception {
//        var warehouse = WarehouseDto.warehouseDtoBuilder().id(1L).name("Skladi Toshend").build();
//
//        given(warehouseService.getById(1L)).willReturn(Optional.of(warehouse));
//        mockMvc.perform(get(URI + "/{id}", 1)
//                .contentType(MediaType.APPLICATION_JSON_VALUE))
//                .andDo(print())
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.id").value(1L))
//                .andExpect(jsonPath("$.name").value("Skladi Toshend"));
//    }
//
//    @Test
//    void delete() throws Exception {
//        mockMvc.perform(MockMvcRequestBuilders.delete(URI + "/{id}", 1))
//                .andDo(print())
//                .andExpect(status().isNoContent());
//    }
//
//    @Test
//    void update() throws Exception {
//        var expectedWarehouse = WarehouseDto.warehouseDtoBuilder()
//                .id(1L).name("Skladi Toshkend")
//                .createdDate(LocalDateTime.now())
//                .updatedDate(LocalDateTime.now())
//                .build();
//        given(warehouseService.update(anyLong(), any(WarehouseDto.class)))
//                .willReturn(Optional.ofNullable(expectedWarehouse));
//
//        mockMvc.perform(put(URI + "/{id}", 1L)
//                .contentType(MediaType.APPLICATION_JSON)
//                .accept(MediaType.APPLICATION_JSON)
//                .content(mapper.writeValueAsString(expectedWarehouse)))
//                .andDo(print())
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.name").value("Skladi Toshkend"));
//    }
//
//    @Test
//    void create() throws Exception {
//        var temp = WarehouseDto.warehouseDtoBuilder().name("Skladi Toshend").build();
//        var expectedWarehouse = WarehouseDto.warehouseDtoBuilder()
//                .id(1L).name("Skladi Toshkend")
//                .createdDate(LocalDateTime.now())
//                .updatedDate(LocalDateTime.now())
//                .build();
//        given(warehouseService.create(temp)).willReturn(expectedWarehouse);
//
//        mockMvc.perform(post(URI)
//                .contentType(MediaType.APPLICATION_JSON)
//                .accept(MediaType.APPLICATION_JSON)
//                .content(mapper.writeValueAsString(temp)))
//                .andDo(print())
//                .andExpect(status().isCreated())
//                .andExpect(jsonPath("$.id").exists())
//                .andExpect(jsonPath("$.name").value("Skladi Toshkend"));
//
//    }
//
//    private Page<WarehouseDto> createPage() {
//        var content = List.of(
//                WarehouseDto.warehouseDtoBuilder()
//                        .id(1L)
//                        .name("Skladi Toshend")
//                        .createdDate(LocalDateTime.now())
//                        .updatedDate(LocalDateTime.now())
//                        .build(),
//                WarehouseDto.warehouseDtoBuilder()
//                        .id(2L)
//                        .name("Skladi Kulob")
//                        .createdDate(LocalDateTime.now())
//                        .updatedDate(LocalDateTime.now())
//                        .build(),
//                WarehouseDto.warehouseDtoBuilder()
//                        .id(3L)
//                        .name("Skladi Kulob222")
//                        .createdDate(LocalDateTime.now())
//                        .updatedDate(LocalDateTime.now())
//                        .build());
//        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
//    }
//}