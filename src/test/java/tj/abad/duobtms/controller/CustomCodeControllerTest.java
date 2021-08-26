package tj.abad.duobtms.controller;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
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
import tj.abad.duobtms.database.model.CustomCode;
import tj.abad.duobtms.database.model.CustomCode_;
import tj.abad.duobtms.database.model.Product;
import tj.abad.duobtms.database.model.Unit;
import tj.abad.duobtms.dto.CargoTypeDto;
import tj.abad.duobtms.dto.CustomCodeDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.mapper.CustomCodeMapper;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.security.JwtRequestFilter;
import tj.abad.duobtms.service.CustomCodeService;

import java.util.List;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


@WebMvcTest(value = CustomCodeController.class, excludeFilters = {@ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE,
        value = {JwtRequestFilter.class, WebSecurityConfigurer.class})},
        excludeAutoConfiguration = {SecurityAutoConfiguration.class, SecurityFilterAutoConfiguration.class})
@AutoConfigureMockMvc(addFilters = true)
class CustomCodeControllerTest {

    public final String URL = "/customs-codes";

    @Autowired
    MockMvc mockMvc;

    @MockBean
    CustomCodeService customCodeService;

    @Autowired
    ObjectMapper mapper;

    @Test
    void create() throws Exception {



        var actualDto = CustomCodeDto.customCodeDtoBuilder()
                .code("test01")
                .price(100)
                .baseRate(100)
                .vat(100)
                .totalRate(200)
                .description("Test description")
                .unit(Unit.THING).build();

        var expectedDto = CustomCodeDto.customCodeDtoBuilder().id(1L)
                .code("test01")
                .price(100)
                .baseRate(100)
                .vat(100)
                .totalRate(200)
                .description("Test description")
                .unit(Unit.THING).build();

        when(customCodeService.save(actualDto)).thenReturn(expectedDto);

        mockMvc.perform(post(URL).contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(actualDto)))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.code").value("test01"));


    }

    @Test
    void update() throws Exception {

        var expectedDto = CustomCodeDto.customCodeDtoBuilder().id(1L)
                .code("test01")
                .price(100)
                .baseRate(100)
                .vat(100)
                .totalRate(200)
                .description("Test description")
                .unit(Unit.THING).build();

        when(customCodeService.update(any(CustomCodeDto.class))).thenReturn(expectedDto);

        mockMvc.perform(put(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(expectedDto)))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.code").value("test01"));

    }

    @Test
    void delete() throws Exception {
        mockMvc.perform(MockMvcRequestBuilders.delete(URL + "/{id}", 1))
                .andDo(print())
                .andExpect(status().isOk());
    }

    @Test
    void getAll() throws Exception {

        var params = new GetAllRequestParams();
        params.setSearch("test");
        when(customCodeService.getAll(params)).thenReturn(createPage());
        mockMvc.perform(get(URL).queryParam("search", "test").contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.content[*].id", containsInAnyOrder(1, 2, 3)));
    }

    private Page<CustomCodeDto> createPage() {
        var content = List.of(CustomCodeDto.customCodeDtoBuilder().id(1L)
                        .code("test01")
                        .price(100)
                        .baseRate(100)
                        .vat(100)
                        .totalRate(200)
                        .description("Test description")
                        .unit(Unit.THING).build(),
                CustomCodeDto.customCodeDtoBuilder().id(2L)
                        .code("test02")
                        .price(100)
                        .baseRate(100)
                        .vat(100)
                        .totalRate(200)
                        .description("Test description")
                        .unit(Unit.THING).build(),
                CustomCodeDto.customCodeDtoBuilder().id(3L)
                        .code("test03")
                        .price(100)
                        .baseRate(100)
                        .vat(100)
                        .totalRate(200)
                        .description("Test description")
                        .unit(Unit.THING).build());
        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
    }
}