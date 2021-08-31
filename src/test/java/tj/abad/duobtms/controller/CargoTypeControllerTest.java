//package tj.abad.duobtms.controller;
//
//import com.fasterxml.jackson.databind.ObjectMapper;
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
//import tj.abad.duobtms.dto.CargoTypeDto;
//import tj.abad.duobtms.request.GetAllRequestParams;
//import tj.abad.duobtms.security.JwtRequestFilter;
//import tj.abad.duobtms.service.CargoTypeService;
//
//import java.util.List;
//
//import static org.hamcrest.Matchers.containsInAnyOrder;
//import static org.hamcrest.Matchers.hasSize;
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.Mockito.when;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@WebMvcTest(value = CargoTypeController.class, excludeFilters = {@ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE,
//        value = {JwtRequestFilter.class, WebSecurityConfigurer.class})},
//        excludeAutoConfiguration = {SecurityAutoConfiguration.class, SecurityFilterAutoConfiguration.class})
//@AutoConfigureMockMvc(addFilters = true)
//class CargoTypeControllerTest {
//
//    private final String URL = "/cargos-types";
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private CargoTypeService cargoTypeService;
//
//    @Autowired
//    private ObjectMapper mapper;
//
//    @Test
//    void create() throws Exception {
//
//        CargoTypeDto actual = CargoTypeDto.cargoTypeBuilder()
//                .name("Test")
//                .manualPrice(false)
//                .negotiatedPrice(false)
//                .calculationRateWeight(true)
//                .discount(false).build();
//        CargoTypeDto expected = CargoTypeDto.cargoTypeBuilder().id(1L)
//                .name("Test")
//                .manualPrice(false)
//                .negotiatedPrice(false)
//                .calculationRateWeight(true)
//                .discount(false).build();
//
//
//        when(cargoTypeService.save(actual)).thenReturn(expected);
//
//        mockMvc.perform(post(URL).contentType(MediaType.APPLICATION_JSON)
//                .accept(MediaType.APPLICATION_JSON)
//                .content(mapper.writeValueAsString(actual)))
//                .andDo(print())
//                .andExpect(status().isAccepted())
//                .andExpect(jsonPath("$.id").exists())
//                .andExpect(jsonPath("$.name").value("Test"));
//
//    }
//
//    @Test
//    void update() throws Exception {
//
//        CargoTypeDto expected = CargoTypeDto.cargoTypeBuilder().id(1L)
//                .name("Test")
//                .manualPrice(false)
//                .negotiatedPrice(false)
//                .calculationRateWeight(true)
//                .discount(false).build();
//
//        when(cargoTypeService.update(any(CargoTypeDto.class))).thenReturn(expected);
//
//        mockMvc.perform(put(URL)
//                .contentType(MediaType.APPLICATION_JSON)
//                .accept(MediaType.APPLICATION_JSON)
//                .content(mapper.writeValueAsString(expected)))
//                .andDo(print())
//                .andExpect(status().isAccepted())
//                .andExpect(jsonPath("$.name").value("Test"));
//    }
//
//    @Test
//    void delete() throws Exception {
//
//        mockMvc.perform(MockMvcRequestBuilders.delete(URL + "/{id}", 1))
//                .andDo(print())
//                .andExpect(status().isOk());
//
//    }
//
//    @Test
//    void getAll() throws Exception {
//        var params = new GetAllRequestParams();
//        params.setSearch("Test");
//        when(cargoTypeService.getAll(params)).thenReturn(createPage());
//        mockMvc.perform(get(URL).queryParam("search", "Test").contentType(MediaType.APPLICATION_JSON))
//                .andDo(print())
//                .andExpect(status().isAccepted())
//                .andExpect(jsonPath("$.content[*].id", containsInAnyOrder(1, 2, 3)));
//    }
//
//    @Test
//    void testGetAll() throws Exception {
//
//        when(cargoTypeService.getAll()).thenReturn(createPage().getContent());
//        mockMvc.perform(get(URL + "/all").contentType(MediaType.APPLICATION_JSON))
//                .andDo(print())
//                .andExpect(status().isAccepted())
//                .andExpect(jsonPath("$", hasSize(3)))
//                .andExpect(jsonPath("$[*].id", containsInAnyOrder(1, 2, 3)));
//    }
//
//    private Page<CargoTypeDto> createPage() {
//        var content = List.of(CargoTypeDto.cargoTypeBuilder().id(1L)
//                        .name("Test1")
//                        .manualPrice(false)
//                        .negotiatedPrice(false)
//                        .calculationRateWeight(true)
//                        .discount(false).build(),
//                CargoTypeDto.cargoTypeBuilder().id(2L)
//                        .name("Test2")
//                        .manualPrice(false)
//                        .negotiatedPrice(false)
//                        .calculationRateWeight(true)
//                        .discount(false).build(),
//                CargoTypeDto.cargoTypeBuilder().id(3L)
//                        .name("Test3")
//                        .manualPrice(false)
//                        .negotiatedPrice(false)
//                        .calculationRateWeight(true)
//                        .discount(false).build());
//        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
//    }
//}