package com.ecommerce.service;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.ecommerce.dto.ProductDTO;
import com.ecommerce.model.Product;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.utils.ResponseUtils;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class ProductService {
    @Autowired
    private final ProductRepository productRepository;

    public ResponseEntity<?> getAllProducts() {
        try {
            List<Product> product = productRepository.findAll();
            return ResponseEntity.status(200)
                    .body(ResponseUtils.success(product));
        } catch (Exception e) {
            return ResponseEntity.status(500)
                    .body(ResponseUtils.error("Get All Products Failed: " + e.getMessage()));
        }
    }

    public ResponseEntity<?> getProductById(Long id) {
        try {
            return productRepository.findById(id)
                    .map(product -> ResponseEntity.ok(ResponseUtils.success(product)))
                    .orElse(ResponseEntity.status(404).body(ResponseUtils.error("Product not found")));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(ResponseUtils.error("Get Product Failed: " + e.getMessage()));
        }
    }

    public ResponseEntity<?> createProduct(Product product) {
        try {
            product.setUpdateAt(new Date());
            Product savedProduct = productRepository.save(product);
            if (savedProduct == null) {
                return ResponseEntity.status(500).body(Map.of(
                        "message", "Create Product Failed: Product could not be saved"));
            }
            return ResponseEntity.status(201).body(ResponseUtils.success(savedProduct));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                    "message", "Create Product Failed: " + e.getMessage()));
        }
    }

    public ResponseEntity<?> updateProduct(Long id, ProductDTO productDTO) {
        try {
            Product existingProduct = productRepository.findById(id).orElse(null);
            if (existingProduct == null) {
                return ResponseEntity.status(404).body("Product not found");
            }

            if (productDTO.getName() != null) {
                existingProduct.setName(productDTO.getName());
            }
            if (productDTO.getPrice() != 0) {
                existingProduct.setPrice(productDTO.getPrice());
            }
            if (productDTO.getDescription() != null) {
                existingProduct.setDescription(productDTO.getDescription());
            }
            existingProduct.setUpdateAt(new Date());

            productRepository.save(existingProduct);

            return ResponseEntity.status(200).body(ResponseUtils.success(existingProduct));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                    "message", "Update Product Failed: " + e.getMessage()));
        }
    }

    public ResponseEntity<?> deleteProduct(Long id) {
        try {
            if (!productRepository.existsById(id)) {
                return ResponseEntity.status(404).body(Map.of("message", "Product not found"));
            }
            productRepository.deleteById(id);
            return ResponseEntity.status(200).body(ResponseUtils.success("Product deleted successfully"));
        } catch (Exception e) {
            return ResponseEntity.status(500).body(Map.of(
                    "message", "Delete Product Failed: " + e.getMessage()));
        }
    }
}