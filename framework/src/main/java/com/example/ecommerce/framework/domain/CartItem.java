package com.example.ecommerce.framework.domain;

import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@SQLDelete(sql = "UPDATE CART_ITEMS SET deleted = true WHERE id = ?")
@Where(clause = " deleted = false")
@Entity
@Table(name = "CART_ITEMS", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"CART_ID", "PRODUCT_ID"}, name = "unique_cart_product")
})
public class CartItem extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CART_ID", nullable = false)
    private ShoppingCart shoppingCart;

    // به دلیل Soft Delete روی Product، استفاده از NotFoundAction.IGNORE باعث می‌شود
    // اگر محصول حذف شده بود، شی Product برابر null شود و خطا نگیریم.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PRODUCT_ID", nullable = false)
    @org.hibernate.annotations.NotFound(action = org.hibernate.annotations.NotFoundAction.IGNORE)
    private Product product;

    @Column(name = "QUANTITY", nullable = false)
    private Integer quantity;
}
