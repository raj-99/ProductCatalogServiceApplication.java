package com.example.productcatalogservice.controllers;

import com.example.productcatalogservice.dtos.ProductDto;
import com.example.productcatalogservice.models.Product;
import com.example.productcatalogservice.services.IProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ProductController.class)
public class ProductControllerMvcTest {

    @MockitoBean
    private IProductService productService;

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    public void TestGetAllProducts_RunSuccessfully() throws Exception {


        // MOCKING
        Product product = new Product();

        product.setId(1L);
        product.setName("iPhone");

        Product  product2 = new Product();
        product2.setId(2L);
        product2.setName("MacBook Pro");

        List<Product> productList = new ArrayList<>();
        productList.add(product);
        productList.add(product2);
        when(productService.getAllProducts()).thenReturn(productList);

        // END MOCKING

        //MOCKING FOR RESPONSE

        ProductDto productDto = new ProductDto();
        productDto.setId(1L);
        productDto.setName("iPhone");

        ProductDto productDto2 = new ProductDto();
        productDto2.setId(2L);
        productDto2.setName("MacBook Pro");

        // END MOCKING

        List<ProductDto> productDtoList = new ArrayList<>();
        productDtoList.add(productDto);
        productDtoList.add(productDto2);

        //java object <-->  JSON <--> String
        String response = objectMapper.writeValueAsString(productDtoList);


        mockMvc.perform(get("/products")) // Act
                .andExpect(status().isOk()) // Assert
                .andExpect(content().string(response));
    }

}
