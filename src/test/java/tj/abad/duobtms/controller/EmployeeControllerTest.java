package tj.abad.duobtms.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.SecurityFilterAutoConfiguration;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.FilterType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.web.WebSecurityConfigurer;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import tj.abad.duobtms.database.model.Employee;
import tj.abad.duobtms.dto.ClientDto;
import tj.abad.duobtms.dto.EmployeeDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.security.JwtRequestFilter;
import tj.abad.duobtms.service.EmployeeService;

import java.util.List;
import java.util.Optional;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(value = EmployeeController.class, excludeFilters = {@ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE,
        value = {JwtRequestFilter.class, WebSecurityConfigurer.class})},
        excludeAutoConfiguration = {SecurityAutoConfiguration.class, SecurityFilterAutoConfiguration.class})
@AutoConfigureMockMvc(addFilters = true)
class EmployeeControllerTest {

    private final String URL = "/employees";

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private EmployeeService employeeService;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void create() throws Exception {

        var actual = EmployeeDto.employeeDtoBuilder()
                .name("Test")
                .birthdate("26-07-1994")
                .address("Namat Qara 74/5")
                .phoneNumber("915400323")
                .username("dilovar")
                .password("12345")
                .code("DM-6")
                .build();

        var expected = EmployeeDto.employeeDtoBuilder().id(1L)
                .name("Test")
                .birthdate("26-07-1994")
                .address("Namat Qara 74/5")
                .phoneNumber("915400323")
                .username("dilovar")
                .password("12345")
                .code("DM-6")
                .build();

        when(employeeService.save(actual)).thenReturn(expected);

        mockMvc.perform(post(URL).contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(actual)))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Test"));

    }

//    @Test
//    void update() {
//    }

    @Test
    void delete() throws Exception {

        mockMvc.perform(MockMvcRequestBuilders.delete(URL + "/{id}", 1))
                .andDo(print())
                .andExpect(status().isOk());

    }

    @Test
    void getAll() throws Exception {

        var params = new GetAllRequestParams();
        params.setSearch("Test");
        when(employeeService.getAll(params)).thenReturn(createPage());
        mockMvc.perform(get(URL).queryParam("search", "Test").contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.content[*].id", containsInAnyOrder(1, 2, 3)));

    }

    @Test
    void uploadImage() {
    }

    @Test
    void getById() throws Exception {

        var actual = EmployeeDto.employeeDtoBuilder().id(1L)
                .name("Test")
                .birthdate("26-07-1994")
                .address("Namat Qara 74/5")
                .phoneNumber("915400323")
                .username("dilovar")
                .password("12345")
                .code("DM-6")
                .build();

        when(employeeService.getById(1L)).thenReturn(actual);

        mockMvc.perform(get(URL + "/{id}", 1)
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Test"));
    }

    @Test
    void deleteProfileImage() {
    }

    @Test
    void loadProfileImage() {
    }

    @Test
    void changePassword() {
    }

    private Page<EmployeeDto> createPage() {
        var content = List.of(EmployeeDto.employeeDtoBuilder().id(1L)
                        .name("Test1")
                        .birthdate("26-07-1994")
                        .address("Namat Qara 74/5")
                        .phoneNumber("915400323")
                        .username("dilovar1")
                        .password("12345")
                        .code("DM-6")
                        .build(),
                EmployeeDto.employeeDtoBuilder().id(2L)
                        .name("Test2")
                        .birthdate("26-07-1994")
                        .address("Namat Qara 74/5")
                        .phoneNumber("915400323")
                        .username("dilovar2")
                        .password("12345")
                        .code("DM-6")
                        .build(),
                EmployeeDto.employeeDtoBuilder().id(3L)
                        .name("Test3")
                        .birthdate("26-07-1994")
                        .address("Namat Qara 74/5")
                        .phoneNumber("915400323")
                        .username("dilovar3")
                        .password("12345")
                        .code("DM-6")
                        .build());
        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
    }
}