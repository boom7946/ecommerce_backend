package com.ecommerce.controller;

import java.util.Date;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecommerce.dto.ProductDTO;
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
    public ResponseEntity<?> getProductById(@RequestBody Map<String, Object> request) {
        if (request == null || !request.containsKey("product_id")) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Invalid request body"));
        }

        try {
            Number idNumber = (Number) request.get("product_id");
            Long productId = idNumber.longValue();

            return productService.getProductById(productId);
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Invalid product_id format"));
        }
    }

    @PostMapping("update_product")
    public ResponseEntity<?> updateProduct(@RequestBody ProductDTO productDTO) {
        if (productDTO == null || productDTO.getId() == null) {
            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Invalid product data"));
        }

        try {
            ResponseEntity<?> result = productService.updateProduct(productDTO.getId(), productDTO);
            return result;
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(Map.of("message", "Update Product Failed: " + e.getMessage()));
        }
    }

}
