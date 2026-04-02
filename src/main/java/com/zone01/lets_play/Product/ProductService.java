package com.zone01.lets_play.Product;

import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // update
    public Product updateProduct(Long id) {
        Product product = productRepository.findById(id).orElse(null);
        if (product != null) {
            return productRepository.save(product);
        }
        return null;
    }

    public Product saveProduct(Product product) {
        return productRepository.save(product);
    }

    public Product getProductByName(String name) {
        return productRepository.findByName(name);
    }

    public Product getUpdatedProduct(String id) {
        return productRepository.findById(id).orElse(null);
    }

    public Product getProductByOwnerId(String ownerId) {
        return productRepository.findByOwnerId(ownerId);
    }

    public void deleteProduct(String id) {
        productRepository.deleteById(id);
    }
    
}