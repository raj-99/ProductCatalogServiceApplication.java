package com.example.productcatalogservice.controllers;

import com.example.productcatalogservice.dtos.CategoryDto;
import com.example.productcatalogservice.dtos.ProductDto;
import com.example.productcatalogservice.models.Category;
import com.example.productcatalogservice.models.Product;
import com.example.productcatalogservice.services.IProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

/* Because we want spring to create a bean(singleton object) of this class and manage it,
we annotate it with @RestController */
@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
//    @Qualifier("fakeStoreProductService")
    private IProductService productService;

    // To get details by id
    // This annotation is used to map HTTP GET requests to the getProductById method.
    // The {id} in the URL indicates that this part of the URL will be a variable that will be passed to the method as a parameter.
    @GetMapping("{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable("id") Long productId) {
        if(productId == 0) {
            throw new IllegalArgumentException("Please pass productId greater than 0");
            // return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        } else if(productId < 0) {
            throw new IllegalArgumentException("Invalid productId");
        }
        Product product = productService.getProductById(productId);
        if(product == null) throw new RuntimeException("Product is not available");
        ProductDto productDto = from(product);
        return new ResponseEntity<>(productDto, HttpStatus.OK);
    }

    @PutMapping("{id}")
    public ProductDto replaceProductById(@PathVariable("id") Long productId, @RequestBody ProductDto input) {
        Product inputProduct = from(input);
        Product replacedProduct = productService.replaceProduct(productId, inputProduct);
        return from(replacedProduct);
    }

    @GetMapping
    public List<ProductDto> getAllProducts() {
        List<Product> products = productService.getAllProducts();
//        List<ProductDto> productDtos = new ArrayList<>();
//        for(Product product : products) {
//            productDtos.add(from(product));
//        }

        return products.stream().map(this::from).toList();
    }

    // To create a new product
    @PostMapping
    public ProductDto createProduct(@RequestBody ProductDto product) {
        Product response = productService.addProduct(from(product));
        if(response != null) {
            return from(response);
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public void deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
    }

    private ProductDto from(Product product) {
        ProductDto productDto = new ProductDto();
        productDto.setName(product.getName());
        productDto.setId(product.getId());
        productDto.setDescription(product.getDescription());
        productDto.setPrice(product.getPrice());
        productDto.setImageUrl(product.getImgUrl());
        if(product.getCategory() != null) {
            CategoryDto categoryDto = new CategoryDto();
            categoryDto.setDescription(product.getCategory().getDescription());
            categoryDto.setName(product.getCategory().getName());
            categoryDto.setId(product.getCategory().getId());
            productDto.setCategory(categoryDto);
        }

        return productDto;
    }

    private Product from(ProductDto productDto) {
        Product product = new Product();
        product.setName(productDto.getName());
        product.setId(productDto.getId());
        product.setDescription(productDto.getDescription());
        product.setPrice(productDto.getPrice());
        product.setImgUrl(productDto.getImageUrl());
        if(productDto.getCategory() != null) {
            Category category = new Category();
            category.setDescription(productDto.getCategory().getDescription());
            category.setName(productDto.getCategory().getName());
            category.setId(productDto.getCategory().getId());
            product.setCategory(category);
        }

        return product;
    }
}
