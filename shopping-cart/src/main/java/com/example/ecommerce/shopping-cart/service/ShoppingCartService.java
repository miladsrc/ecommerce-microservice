package com.example.ecommerce.product.service;

import com.example.ecommerce.auth.domain.CartItem;
import com.example.ecommerce.dto.request.CartItemRequestDto;
import com.example.ecommerce.dto.response.ShoppingCartResponseDto;
import com.example.ecommerce.auth.mapper.ShoppingCartMapper;
import com.example.ecommerce.auth.repository.ProductRepository;
import com.example.ecommerce.auth.repository.ShoppingCartRepository;
import com.example.ecommerce.user.domain.Users;
import com.example.ecommerce.user.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ShoppingCartService {

    private final ShoppingCartRepository cartRepository;
    private final ProductRepository productRepository;
    private final UserRepository usersRepository;
    private final ShoppingCartMapper cartMapper;

    @Transactional
    public void addItemToCart(Long userId, CartItemRequestDto requestDto) {
        // ۱. پیدا کردن یا ساختن سبد فعال برای کاربر
        com.example.ecommerce.auth.domain.ShoppingCart cart = cartRepository.findByUserIdAndStatus(userId, com.example.ecommerce.auth.domain.CartStatus.CART_STATUS_ACTIVE)
                .orElseGet(() -> createNewCart(userId));

        // ۲. واکشی محصول
        com.example.ecommerce.auth.domain.Product product = productRepository.findById(requestDto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found or not available!"));

        // ۳. بررسی موجودی فعلی فروشگاه
        if (product.getStockQuantity() < requestDto.getQuantity()) {
            throw new RuntimeException("Not enough stock available!");
        }

        // ۴. بررسی اینکه آیا کالا از قبل در سبد هست یا خیر
        Optional<com.example.ecommerce.auth.domain.CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct() != null && item.getProduct().getId().equals(product.getId()))
                .findFirst();

        if (existingItem.isPresent()) {
            existingItem.get().setQuantity(existingItem.get().getQuantity() + requestDto.getQuantity());
        } else {
            com.example.ecommerce.auth.domain.CartItem newItem = CartItem.builder()
                    .shoppingCart(cart)
                    .product(product)
                    .quantity(requestDto.getQuantity())
                    .build();
            cart.getItems().add(newItem);
        }

        cartRepository.save(cart);
    }

    @Transactional(readOnly = true)
    public ShoppingCartResponseDto getActiveCart(Long userId) {
        com.example.ecommerce.auth.domain.ShoppingCart cart = cartRepository.findByUserIdAndStatus(userId, com.example.ecommerce.auth.domain.CartStatus.CART_STATUS_ACTIVE)
                .orElseThrow(() -> new RuntimeException("Active cart not found!"));
        
        return cartMapper.toResponseDto(cart);
    }

    private com.example.ecommerce.auth.domain.ShoppingCart createNewCart(Long userId) {
        Users user = usersRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found!"));
        com.example.ecommerce.auth.domain.ShoppingCart cart = com.example.ecommerce.auth.domain.ShoppingCart.builder()
                .user(user)
                .status(com.example.ecommerce.auth.domain.CartStatus.CART_STATUS_ACTIVE)
                .build();
        return cartRepository.save(cart);
    }
}
