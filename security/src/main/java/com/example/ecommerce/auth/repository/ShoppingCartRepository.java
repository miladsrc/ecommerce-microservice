package com.example.ecommerce.auth.repository;

import com.example.ecommerce.auth.domain.CartStatus;
import com.example.ecommerce.auth.domain.ShoppingCart;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ShoppingCartRepository extends JpaRepository<com.example.ecommerce.auth.domain.ShoppingCart, Long> {
    Optional<ShoppingCart> findByUserIdAndStatus(Long userId, CartStatus status);
}
