package com.zone01.lets_play.Product;

import java.util.List;
import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
public interface ProductRepository extends MongoRepository<Product, String>{
    Product findByName(String name);
    List<Product> findByOwnerId(String ownerId);
    Optional<Product> findById(String id);
}
