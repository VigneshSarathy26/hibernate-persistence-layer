package com.ecommerce.api.controller;

import com.ecommerce.api.dto.ProductResponseDTO;
import com.ecommerce.api.model.ProductReview;
import com.ecommerce.api.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @PostMapping("/{id}/reviews")
    public ResponseEntity<Void> addReview(@PathVariable Long id, @RequestBody ProductReview review) {
        review.setCreatedAt(LocalDateTime.now());
        productService.addReview(id, review);
        return ResponseEntity.ok().build();
    }
}
