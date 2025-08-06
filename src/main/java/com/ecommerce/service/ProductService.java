package com.ecommerce.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ecommerce.model.Product;
import com.ecommerce.utils.ResponseUtils;

@Service
public class ProductService {
    private final Map<Long, Product> productMap = new HashMap<>();
    private long nextId = 1;

    public ResponseEntity<?> getAllProducts() {
        try {
            var product = new ArrayList<>(productMap.values());
            return ResponseEntity.status(200)
                    .body(ResponseUtils.success(product));
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(ResponseUtils.error("Get All Products Failed: " + e.getMessage()));
        }
    }

    public ResponseEntity<?> getProductById(Long id) {
        try {
            Product product = productMap.get(id);
            if (product == null) {
                return ResponseEntity.status(404).body(ResponseUtils.error("Product not found"));
            }
            return ResponseEntity.ok(ResponseUtils.success(product));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(ResponseUtils.error("Get  Products Failed: " + e.getMessage()));
        }
    }

    public ResponseEntity<?> createProduct(Product product) {
        try {
            product.setId(nextId++);
            productMap.put(product.getId(), product);
            return ResponseEntity.status(201).body(ResponseUtils.success(product));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                    "message", "Create Product Failed: " + e.getMessage()));
        }
    }

    public Product updateProduct(Long id, Product product) {
        if (!productMap.containsKey(id)) {
            return null;
        }
        product.setId(id);
        productMap.put(id, product);
        return product;
    }

    public boolean deleteProduct(Long id) {
        return productMap.remove(id) != null;
    }
}