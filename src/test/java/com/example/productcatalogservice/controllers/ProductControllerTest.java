package com.example.productcatalogservice.controllers;

import com.example.productcatalogservice.dtos.ProductDto;
import com.example.productcatalogservice.models.Product;
import com.example.productcatalogservice.services.IProductService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@SpringBootTest
public class ProductControllerTest {

    @Autowired
    public ProductController productController;

    @MockitoBean
    public IProductService productService;

    @Test
    public void testGetProductById_NullProduct() {
        Long productId = 25L;
        when(productService.getProductById(productId)).thenReturn(null);

        Exception e = assertThrows(RuntimeException.class, () -> productController.getProductById(productId));

        assertEquals("Product is not available", e.getMessage());
    }

    @Test
    public void TestGetProductById_WithValidId_ReturnsProductSuccessfully() {
        //Arrange
        Long productId = 1L;

        Product product = new Product();
        product.setId(1L);

        when(productService.getProductById(productId)).thenReturn(product);

        //Act
        ResponseEntity<ProductDto> response = productController.getProductById(productId);

        //Assert
        assertNotNull(response);
        assertNotNull(response.getBody());
        assertNotNull(response.getBody().getId());
        assertEquals(productId, response.getBody().getId());
    }

    @Test
    public void TestGetProductById_WithNegativeId_ResultsInIllegalArgumentException() {
        //Arrange
        Long productId = -1L;

        //Act & Assert
        Exception exception = assertThrows(IllegalArgumentException.class, () -> productController.getProductById(productId));
        assertEquals("Invalid productId", exception.getMessage());
    }

    @Test
    public void TestGetProductById_WhereProductServiceReturnsNullProducts_ResultsInRuntimeException() {
        // Arrange
        Long productId = 25L;

        when(productService.getProductById(productId)).thenReturn(null);
        Exception exception = assertThrows(RuntimeException.class, () -> productController.getProductById(productId));
        assertEquals("Product is not available", exception.getMessage());
    }

}
