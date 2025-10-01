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
//import tj.abad.duobtms.dto.ClientDto;
//import tj.abad.duobtms.request.GetAllRequestParams;
//import tj.abad.duobtms.security.JwtRequestFilter;
//import tj.abad.duobtms.service.ClientService;
//
//import java.util.List;
//
//import static org.hamcrest.Matchers.containsInAnyOrder;
//import static org.mockito.Mockito.when;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
//import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.applicationStatus;
//
//
//@WebMvcTest(value = ClientController.class, excludeFilters = {@ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE,
//        value = {JwtRequestFilter.class, WebSecurityConfigurer.class})},
//        excludeAutoConfiguration = {SecurityAutoConfiguration.class, SecurityFilterAutoConfiguration.class})
//@AutoConfigureMockMvc(addFilters = true)
//class ClientControllerTest {
//
//    private final String URL = "/clients";
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private ClientService clientService;
//
//    @Autowired
//    private ObjectMapper mapper;
//
//    @Test
//    void create() throws Exception {
//
//        var actual = ClientDto.clientDtoBuilder()
//                .name("TestClient")
//                .username("clientUsername")
//                .code("cl001")
//                .password("12345")
//                .balance(1000)
//                .placeNumber(100)
//                .amount(10)
//                .birthdate("10.10.1996")
//                .address("Dushanbe")
//                .phoneNumber("987654321").build();
//
//        var expected = ClientDto.clientDtoBuilder().id(1L)
//                .name("TestClient")
//                .username("clientUsername")
//                .code("cl001")
//                .password("12345")
//                .balance(1000)
//                .placeNumber(100)
//                .amount(10)
//                .birthdate("10.10.1996")
//                .address("Dushanbe")
//                .phoneNumber("987654321").build();
//
//        when(clientService.save(actual)).thenReturn(expected);
//
//        mockMvc.perform(post(URL).contentType(MediaType.APPLICATION_JSON)
//                .accept(MediaType.APPLICATION_JSON)
//                .content(mapper.writeValueAsString(actual)))
//                .andDo(print())
//                .andExpect(applicationStatus().isAccepted())
//                .andExpect(jsonPath("$.id").exists())
//                .andExpect(jsonPath("$.name").value("TestClient"));
//
//    }
//
////    @Test
////    void update() {
////    }
//
//    @Test
//    void delete() throws Exception {
//
//        mockMvc.perform(MockMvcRequestBuilders.delete(URL + "/{id}", 1))
//                .andDo(print())
//                .andExpect(applicationStatus().isOk());
//
//    }
//
//    @Test
//    void getAll() throws Exception {
//
//        var params = new GetAllRequestParams();
//        params.setSearch("Test");
//        when(clientService.getAll(params)).thenReturn(createPage());
//        mockMvc.perform(get(URL).queryParam("search", "Test").contentType(MediaType.APPLICATION_JSON))
//                .andDo(print())
//                .andExpect(applicationStatus().isAccepted())
//                .andExpect(jsonPath("$.content[*].id", containsInAnyOrder(1, 2, 3)));
//
//    }
//
//    private Page<ClientDto> createPage() {
//        var content = List.of(ClientDto.clientDtoBuilder().id(1L)
//                        .name("TestClient1")
//                        .username("clientUsername")
//                        .code("cl001")
//                        .password("12345")
//                        .balance(1000)
//                        .placeNumber(100)
//                        .amount(10)
//                        .birthdate("10.10.1996")
//                        .address("Dushanbe")
//                        .phoneNumber("987654321").build(),
//                ClientDto.clientDtoBuilder().id(2L)
//                        .name("TestClient2")
//                        .username("clientUsername")
//                        .code("cl001")
//                        .password("12345")
//                        .balance(1000)
//                        .placeNumber(100)
//                        .amount(10)
//                        .birthdate("10.10.1996")
//                        .address("Dushanbe")
//                        .phoneNumber("987654321").build(),
//                ClientDto.clientDtoBuilder().id(3L)
//                        .name("TestClient3")
//                        .username("clientUsername")
//                        .code("cl001")
//                        .password("12345")
//                        .balance(1000)
//                        .placeNumber(100)
//                        .amount(10)
//                        .birthdate("10.10.1996")
//                        .address("Dushanbe")
//                        .phoneNumber("987654321").build());
//        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
//    }
//}