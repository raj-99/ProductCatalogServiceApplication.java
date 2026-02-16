package com.example.productcatalogservice.models;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class Product extends BaseModel {
    private String name;
    private String description;
    private String imgUrl;
    private Category category;
    private Double price;
    private Long quantity;
}
