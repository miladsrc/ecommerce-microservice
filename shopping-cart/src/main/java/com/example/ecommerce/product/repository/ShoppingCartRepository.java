package com.example.ecommerce.product.repository;

import com.example.ecommerce.product.domain.CartStatus;
import com.example.ecommerce.product.domain.ShoppingCart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ShoppingCartRepository extends JpaRepository<ShoppingCart, Long> {
    Optional<ShoppingCart> findByUserIdAndStatus(Long userId, CartStatus status);
}
