package com.zone01.lets_play.Product;

import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public Product getProductByName(String name) {
        return productRepository.findByName(name);
    }

    public Product getProductByOwnerId(String ownerId) {
        return productRepository.findByOwnerId(ownerId);
    }

    public void deleteProduct(String id) {
        productRepository.deleteById(id);
    }
    
}