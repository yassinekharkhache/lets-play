package com.zone01.lets_play.Product;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document("products")
public class ProductModel {
    @Id
    private String id;
    private String name;
    private String description;
    private String ownerId;
}