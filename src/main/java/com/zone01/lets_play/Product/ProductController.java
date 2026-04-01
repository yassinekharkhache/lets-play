package com.zone01.lets_play.Product;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    @GetMapping("/products")
    public ResponseEntity<Map<String, String>>GetProduct(){
        return null;
    }

    @PostMapping("/products/")
    public ResponseEntity<Map<String, String>>AddProduct(){
        return null;
    }

    @PutMapping("/products/")
    public ResponseEntity<Map<String, String>>UpdateProduct(){
        return null;
    }
}
