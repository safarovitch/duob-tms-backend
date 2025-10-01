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
//import tj.abad.duobtms.dto.TariffDto;
//import tj.abad.duobtms.request.GetAllRequestParams;
//import tj.abad.duobtms.security.JwtRequestFilter;
//import tj.abad.duobtms.service.TariffService;
//
//import java.time.LocalDate;
//import java.util.List;
//
//import static org.mockito.BDDMockito.given;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@WebMvcTest(value = TariffController.class, excludeFilters = {@ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE,
//        value = {JwtRequestFilter.class, WebSecurityConfigurer.class})},
//        excludeAutoConfiguration = {SecurityAutoConfiguration.class, SecurityFilterAutoConfiguration.class})
//@AutoConfigureMockMvc(addFilters = false)
//class TariffControllerTest {
//    private final static String URI = "/tariffs";
//
//    @MockBean
//    private TariffService tariffService;
//    @Autowired
//    private MockMvc mockMvc;
//    @Autowired
//    private ObjectMapper mapper;
//
//    @Test
//    void create() throws Exception {
//        var temp = TariffDto.tariffDtoBuilder()
//                .name("Test")
//                .description("Test description")
//                .cubedPrice(1000)
//                .kgNegotiatedPrice(100)
//                .kgPrice(200)
//                .bottomMassInCube(300)
//                .middleDiscount(400)
//                .kgNormInCube(500)
//                .maxRoadMassInCube(600)
//                .maxRoadCube(300)
//                .maxRoadMass(500)
//                .warehouseId(1L)
//                .build();
//        var expected = TariffDto.tariffDtoBuilder()
//                .id(1L)
//                .name("Test")
//                .description("Test description")
//                .cubedPrice(1000)
//                .kgNegotiatedPrice(100)
//                .kgPrice(200)
//                .bottomMassInCube(300)
//                .middleDiscount(400)
//                .kgNormInCube(500)
//                .maxRoadMassInCube(600)
//                .maxRoadCube(300)
//                .maxRoadMass(500)
//                .createdDate(LocalDate.now())
//                .updatedDate(LocalDate.now())
//                .build();
//        given(tariffService.save(temp)).willReturn(expected);
//
//        mockMvc.perform(post(URI)
//                .contentType(MediaType.APPLICATION_JSON)
//                .accept(MediaType.APPLICATION_JSON)
//                .content(mapper.writeValueAsString(temp)))
//                .andDo(print())
//                .andExpect(status().isAccepted())
//                .andExpect(jsonPath("$.id").exists())
//                .andExpect(jsonPath("$.name").value("Test"));
//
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
//    void getAll() throws Exception {
//        var params = new GetAllRequestParams();
//        params.setSearch("Tes");
//        given(tariffService.getAll(params)).willReturn(createPage());
//        mockMvc.perform(get(URI).queryParam("search", "Tes")
//                .contentType(MediaType.APPLICATION_JSON_VALUE))
//                .andDo(print())
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.content[*].id").isNotEmpty())
//                .andExpect(jsonPath("$.content[0].name").value("Test"));
//    }
//
//    private Page<TariffDto> createPage() {
//        var content = List.of(
//                TariffDto.tariffDtoBuilder()
//                        .id(1L)
//                        .name("Test")
//                        .description("Test description")
//                        .cubedPrice(1000)
//                        .kgNegotiatedPrice(100)
//                        .kgPrice(200)
//                        .bottomMassInCube(300)
//                        .middleDiscount(400)
//                        .kgNormInCube(500)
//                        .maxRoadMassInCube(600)
//                        .maxRoadCube(300)
//                        .maxRoadMass(500)
//                        .build(),
//                TariffDto.tariffDtoBuilder()
//                        .id(2L)
//                        .name("Test2")
//                        .description("Test2 description")
//                        .cubedPrice(1500)
//                        .kgNegotiatedPrice(100)
//                        .kgPrice(200)
//                        .bottomMassInCube(300)
//                        .middleDiscount(400)
//                        .kgNormInCube(500)
//                        .maxRoadMassInCube(600)
//                        .maxRoadCube(300)
//                        .maxRoadMass(500)
//                        .build(),
//                TariffDto.tariffDtoBuilder()
//                        .id(3L)
//                        .name("Test3")
//                        .description("Test3 description")
//                        .cubedPrice(1800)
//                        .kgNegotiatedPrice(200)
//                        .kgPrice(300)
//                        .bottomMassInCube(300)
//                        .middleDiscount(400)
//                        .kgNormInCube(500)
//                        .maxRoadMassInCube(600)
//                        .maxRoadCube(300)
//                        .maxRoadMass(500)
//                        .build());
//        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
//    }
//}