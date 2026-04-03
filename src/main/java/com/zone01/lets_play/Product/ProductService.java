package com.zone01.lets_play.Product;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.zone01.lets_play.Product.Dtos.ProductDto;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // update
    public Product updateProduct(String id, Product updatedProduct) {
        Product product = productRepository.findById(id).orElse(null);
        product.setName(updatedProduct.getName());
        product.setDescription(updatedProduct.getDescription());
        product.setPrice(updatedProduct.getPrice());
        return productRepository.save(product);
    }

    public Product saveProduct(ProductDto product, String ownerId) {
        Product productEntity = new Product();
        productEntity.setName(product.name());
        productEntity.setDescription(product.description());
        productEntity.setPrice(product.price());
        productEntity.setOwnerId(ownerId);
        productEntity.setId(UUID.randomUUID().toString());
        return productRepository.save(productEntity);
    }

    public Product getProductByName(String name) {
        return productRepository.findByName(name);
    }

    public void deleteProduct(String id) {
        productRepository.deleteById(id);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

}