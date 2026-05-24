package com.example.ecommerce.product.domain;

import com.example.ecommerce.auth.domain.BaseEntity;
import com.example.ecommerce.auth.domain.CartItem;
import com.example.ecommerce.auth.domain.CartStatus;
import com.example.ecommerce.user.domain.Users;
import jakarta.persistence.*;
import lombok.*;
import lombok.experimental.SuperBuilder;
import org.hibernate.annotations.SQLDelete;
import org.hibernate.annotations.Where;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
@SQLDelete(sql = "UPDATE SHOPPING_CARTS SET deleted = true WHERE id = ?")
@Where(clause = " deleted = false")
@Entity
@Table(name = "SHOPPING_CARTS")
public class ShoppingCart extends BaseEntity {

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "USER_ID", nullable = false)
    private Users user;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    @Column(name = "STATUS", nullable = false, length = 20)
    private com.example.ecommerce.auth.domain.CartStatus status = CartStatus.CART_STATUS_ACTIVE;

    @Builder.Default
    @OneToMany(mappedBy = "shoppingCart", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<CartItem> items = new ArrayList<>();
}
