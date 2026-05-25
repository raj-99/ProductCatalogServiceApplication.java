package com.example.productcatalogservice.repos;

import com.example.productcatalogservice.models.Product;
import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class ProductRepoTest {

    @Autowired
    private ProductRepo productRepo;

    @Test
    @Transactional //ToDO: In Unit Testing Classes
    public void testQueries() {
        List<Product> productList = productRepo.findProductsByPriceBetween(1D, 500D);
        System.out.println("Products available between 1 and 500 are: " + productList.size());
    }

}