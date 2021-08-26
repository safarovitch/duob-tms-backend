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
import tj.abad.duobtms.dto.CargoTypeDto;
import tj.abad.duobtms.dto.ProductDto;
import tj.abad.duobtms.exception.DuplicateException;
import tj.abad.duobtms.request.GetAllRequestParams;
import tj.abad.duobtms.security.JwtRequestFilter;
import tj.abad.duobtms.service.ProductService;
import tj.abad.duobtms.service.ProviderService;

import java.util.List;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.hasSize;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(value = ProductController.class, excludeFilters = {@ComponentScan.Filter(type = FilterType.ASSIGNABLE_TYPE,
        value = {JwtRequestFilter.class, WebSecurityConfigurer.class})},
        excludeAutoConfiguration = {SecurityAutoConfiguration.class, SecurityFilterAutoConfiguration.class})
@AutoConfigureMockMvc(addFilters = true)
class ProductControllerTest {

    private final String URL = "/products";

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService productService;

    @Autowired
    private ObjectMapper mapper;


    @Test
    void create() throws Exception {

        var actual = ProductDto.productDtoBuilder()
                .name("Test").build();

        var expected = ProductDto.productDtoBuilder()
                .id(1L)
                .name("Test").build();

        when(productService.save(actual)).thenReturn(expected);

        mockMvc.perform(post(URL).contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(actual)))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.name").value("Test"));

    }

    @Test
    void update() throws Exception {

        var expected = ProductDto.productDtoBuilder()
                .id(1L)
                .name("Test").build();

        when(productService.update(any(ProductDto.class))).thenReturn(expected);

        mockMvc.perform(put(URL)
                        .contentType(MediaType.APPLICATION_JSON)
                        .accept(MediaType.APPLICATION_JSON)
                        .content(mapper.writeValueAsString(expected)))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.name").value("Test"));

    }

    @Test
    void delete() throws Exception {

        mockMvc.perform(MockMvcRequestBuilders.delete(URL + "/{productId}", 1))
                .andDo(print())
                .andExpect(status().isOk());

    }

    @Test
    void getAll() throws Exception {

        var params = new GetAllRequestParams();
        params.setSearch("Test");
        when(productService.getAll(params)).thenReturn(createPage());
        mockMvc.perform(get(URL).queryParam("search", "Test").contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.content[*].id", containsInAnyOrder(1, 2, 3)));

    }

    @Test
    void testGetAll() throws Exception {

        when(productService.getAll()).thenReturn(createPage().getContent());
        mockMvc.perform(get(URL + "/all").contentType(MediaType.APPLICATION_JSON))
                .andDo(print())
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$", hasSize(3)))
                .andExpect(jsonPath("$[*].id", containsInAnyOrder(1, 2, 3)));

    }

    private Page<ProductDto> createPage() {
        var content = List.of(
                ProductDto.productDtoBuilder()
                        .id(1L)
                        .name("Test1").build(),
                ProductDto.productDtoBuilder()
                        .id(2L)
                        .name("Test2").build(),
                ProductDto.productDtoBuilder()
                        .id(3L)
                        .name("Test3").build());
        return new PageImpl<>(content, PageRequest.of(1, 10), 10);
    }

}