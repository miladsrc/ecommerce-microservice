package com.example.ecommerce.dto.response;

import com.example.ecommerce.product.domain.ProductCategory;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Setter
@Getter
public class ProductResponseDto {

    private String productName;
    private String description;
    private BigDecimal price;
    private Integer stockQuantity;
    private ProductCategory category;
    private String imageUrl;
    private LocalDateTime createDate;
    private LocalDateTime updateDate;
}


