package com.ecommerce.api.mapper;

import com.ecommerce.api.dto.ProductResponseDTO;
import com.ecommerce.api.model.Category;
import com.ecommerce.api.model.Product;
import com.ecommerce.api.model.ProductReview;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import java.util.List;
import java.util.stream.Collectors;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    @Mapping(target = "categories", expression = "java(mapCategories(product.getCategories()))")
    @Mapping(target = "reviews", source = "reviews")
    ProductResponseDTO toDto(Product product, List<ProductReview> reviews);

    default List<String> mapCategories(java.util.Set<Category> categories) {
        return categories.stream().map(Category::getName).collect(Collectors.toList());
    }
}
