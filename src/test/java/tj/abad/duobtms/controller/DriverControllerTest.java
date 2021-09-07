package tj.abad.duobtms.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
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
import tj.abad.duobtms.database.model.Driver;
import tj.abad.duobtms.dto.DriverDto;
import tj.abad.duobtms.dto.ProviderDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.security.JwtRequestFilter;
import tj.abad.duobtms.service.DriverService;
import tj.abad.duobtms.service.ProviderService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(value = DriverController.class, excludeFilters = {@ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE,
        value = {JwtRequestFilter.class, WebSecurityConfigurer.class})},
        excludeAutoConfiguration = {SecurityAutoConfiguration.class, SecurityFilterAutoConfiguration.class})
@AutoConfigureMockMvc(addFilters = true)
class DriverControllerTest {

    private final String URL = "/drivers";

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private DriverService driverService;

    @Autowired
    private ObjectMapper mapper;

    @Test
    void create() throws Exception {

        var driverDto = DriverDto.driverBuilder()
                .name("Test")
                .address("test01")
                .phoneNumber("0101").build();

        var expected = DriverDto.driverBuilder().id(1L)
                .createdDate(LocalDateTime.now())
                .updatedDate(LocalDateTime.now())
                .name("Test")
                .address("test01")
                .phoneNumber("0101").build();

        when(driverService.create(driverDto)).thenReturn(expected);

        mockMvc.perform(post(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(driverDto)))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Test"));

    }

    @Test
    void update() throws Exception {
        var expected = DriverDto.driverBuilder().id(1L)
                .name("Test")
                .address("test01")
                .phoneNumber("0101").build();

        when(driverService.update(anyLong(), any(DriverDto.class))).thenReturn(Optional.of(expected));

        mockMvc.perform(put(URL + "/{id}", 1L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(expected)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Test"));

    }

    @Test
    void delete() throws Exception {

        mockMvc.perform(MockMvcRequestBuilders.delete(URL + "/{id}", 1))
                .andDo(print())
                .andExpect(status().isNoContent());

    }

    @Test
    void getById() throws Exception {
        var driverDto = DriverDto.driverBuilder().id(1L)
                .name("Test")
                .address("test01")
                .phoneNumber("0101").build();

        when(driverService.getById(1L)).thenReturn(Optional.of(driverDto));

        mockMvc.perform(get(URL + "/{id}", 1)
                        .contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.name").value("Test"));

    }

    @Test
    void getAll() throws Exception {

        var params = new GetAllRequestParams();
        params.setSearch("Tes");
        when(driverService.getAll(params)).thenReturn(createPage());
        mockMvc.perform(get(URL).queryParam("search", "Tes")
                        .contentType(MediaType.APPLICATION_JSON_VALUE))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.content[*].id").isNotEmpty());
    }


    private Page<DriverDto> createPage() {
        var content = List.of(DriverDto.driverBuilder().id(1L)
                        .name("Test1")
                        .address("test01")
                        .phoneNumber("0101").build(),
                DriverDto.driverBuilder().id(2L)
                        .name("Test2")
                        .address("test02")
                        .phoneNumber("0102").build(),
                DriverDto.driverBuilder().id(3L)
                        .name("Test3")
                        .address("test03")
                        .phoneNumber("0103").build());
        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
    }
}