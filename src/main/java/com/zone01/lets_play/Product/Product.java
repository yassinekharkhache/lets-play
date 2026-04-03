package com.zone01.lets_play.Product;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Document("products")
@Data
public class Product {
    @Id
    private String id;
    private String name;
    private String description;
    private double price;
    private String ownerId;
}