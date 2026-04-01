package com.zone01.lets_play.Product;

import org.springframework.data.mongodb.repository.MongoRepository;
public interface ProductRepository extends MongoRepository<Product, String>{
    Product findByName(String name);
    Product findByOwnerId(String ownerId);
    
}
