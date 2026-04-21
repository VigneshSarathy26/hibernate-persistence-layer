package com.ecommerce.api.service;

import com.ecommerce.api.dto.ProductResponseDTO;
import com.ecommerce.api.mapper.ProductMapper;
import com.ecommerce.api.model.Product;
import com.ecommerce.api.model.ProductReview;
import com.ecommerce.api.repository.ProductRepository;
import com.ecommerce.api.repository.ProductReviewRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductReviewRepository reviewRepository;
    private final ProductMapper productMapper;

    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll().stream()
            .map(product -> {
                List<ProductReview> reviews = reviewRepository.findByProductId(product.getId());
                return productMapper.toDto(product, reviews);
            })
            .collect(Collectors.toList());
    }

    @Transactional
    public void addReview(Long productId, ProductReview review) {
        Product product = productRepository.findById(productId)
            .orElseThrow(() -> new RuntimeException("Product not found"));
        
        review.setProductId(product.getId());
        reviewRepository.save(review);
    }
}
