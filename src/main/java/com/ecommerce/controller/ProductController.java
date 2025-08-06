package com.ecommerce.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.model.Product;
import com.ecommerce.service.ProductService;

import lombok.RequiredArgsConstructor;

@RequestMapping("/api/products")
@RequiredArgsConstructor
@RestController
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping("/get_all")
    public ResponseEntity<?> getAllProducts() {
        return productService.getAllProducts();
    }

    @PostMapping("/create_product")
    public ResponseEntity<?> createProduct(@RequestBody Product product) {
        return productService.createProduct(product);
    }

    @PostMapping("get_product_by_id")
    public ResponseEntity<?> getProductById(@RequestBody Long id) {
        if (id == null) {
            return ResponseEntity.badRequest().body("Product ID must not be null");
        }
        return productService.getProductById(id);
    }

}
