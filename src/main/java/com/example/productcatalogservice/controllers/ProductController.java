package com.example.productcatalogservice.controllers;

import com.example.productcatalogservice.models.Product;
import org.springframework.web.bind.annotation.*;

/* Because we want spring to create a bean(singleton object) of this class and manage it,
we annotate it with @RestController */
 @RestController
public class ProductController {

    // To get details by id
    // This annotation is used to map HTTP GET requests to the getProductById method.
    // The {id} in the URL indicates that this part of the URL will be a variable that will be passed to the method as a parameter.
    @GetMapping("/products/{id}")
    public Product getProductById(@PathVariable("id") Long productId) {
        Product product = new Product();
        product.setId(productId);
        return product;
    }

    // To create a new product
    @PostMapping("/products")
    public Product createProduct(@RequestBody Product product) {
        if(product.getId() == null){
            throw new RuntimeException("id not found");
        }
        return product;
    }
}
