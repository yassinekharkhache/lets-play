package com.zone01.lets_play.Product;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.zone01.lets_play.Product.Dtos.ProductDto;
import com.zone01.lets_play.User.User;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/")
    public ResponseEntity<?> getProduct() {
        try {
            return ResponseEntity.ok(productService.getAllProducts());
        } catch (Exception e) {
            return ResponseEntity.status(503).body("Service unavailable");
        }
    }

    @PostMapping("/products")
    public ResponseEntity<?> addProduct(
            @Valid @RequestBody ProductDto product,
            @AuthenticationPrincipal User user) {
        try {
            Product savedProduct = productService.saveProduct(product, user.getId());

            return ResponseEntity.ok(
                    Map.of(
                            "message", "Product added successfully",
                            "product", savedProduct.toString()));

        } catch (Exception e) {
            return ResponseEntity.status(503).body(
                    Map.of("error", "Service unavailable, try later"));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProduct(
            @PathVariable String id,
            @RequestBody Product product) {
        try {
            Product updated = productService.updateProduct(id, product);
            return ResponseEntity.ok(updated);
        } catch (Exception e) {
            return ResponseEntity.status(503).body("Service unavailable");
        }
    }

    

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable String id) {
        try {
            productService.deleteProduct(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.status(503).body("Service unavailable");
        }
    }
}
