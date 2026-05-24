package com.example.ecommerce.framework.domain;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@SQLDelete(sql = "UPDATE PRODUCTS SET deleted = true WHERE id = ?")
@Where(clause =
        " DELETED = FALSE  " +
        "AND " +
        "ON_STOCK = TRUE")
@Entity
@Table(name = "PRODUCTS")
public class Product extends BaseEntity {

    @Column(name = "PRODUCT_NAME", nullable = false, length = 150)
    private String productName;

    @Column(name = "DESCRIPTION", columnDefinition = "TEXT")
    private String description;

    @Column(name = "PRICE", nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    @Column(name = "STOCK_QUANTITY", nullable = false)
    private Integer stockQuantity;

    @Enumerated(EnumType.STRING)
    @Column(name = "CATEGORY", nullable = false, length = 50)
    private ProductCategory category;

    @Column(name = "IMAGE_URL", length = 500)
    private String imageUrl;

    @Builder.Default
    @Column(name = "ON_STOCK", nullable = false)
    private boolean onStock = true;
}
