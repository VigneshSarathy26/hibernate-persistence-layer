package com.ecommerce.api.dto;

import com.ecommerce.api.model.Product;
import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class ProductResponseDTO {
    private Long id;
    private String name;
    private String description;
    private BigDecimal price;
    private Product.ProductStatus status;
    private List<String> categories;
    private List<ProductReviewDTO> reviews;
}

@Data
class ProductReviewDTO {
    private String comment;
    private int rating;
    private String customerEmail;
}
