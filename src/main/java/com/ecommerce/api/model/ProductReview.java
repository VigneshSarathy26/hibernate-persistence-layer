package com.ecommerce.api.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Document(collection = "product_reviews")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductReview {

    @Id
    private String id;
    
    private Long productId; // Reference to SQL Product ID
    
    private String customerEmail;
    
    private String comment;
    
    private int rating;
    
    private LocalDateTime createdAt;
}
