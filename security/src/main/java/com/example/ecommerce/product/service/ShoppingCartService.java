package com.example.ecommerce.product.service;

import com.example.ecommerce.dto.request.CartItemRequestDto;
import com.example.ecommerce.dto.response.ShoppingCartResponseDto;
import com.example.ecommerce.product.domain.*;
import com.example.ecommerce.product.mapper.ShoppingCartMapper;
import com.example.ecommerce.product.repository.ProductRepository;
import com.example.ecommerce.product.repository.ShoppingCartRepository;
import com.example.ecommerce.product.repository.UserRepository;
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
        ShoppingCart cart = cartRepository.findByUserIdAndStatus(userId, CartStatus.CART_STATUS_ACTIVE)
                .orElseGet(() -> createNewCart(userId));

        // ۲. واکشی محصول
        Product product = productRepository.findById(requestDto.getProductId())
                .orElseThrow(() -> new RuntimeException("Product not found or not available!"));

        // ۳. بررسی موجودی فعلی فروشگاه
        if (product.getStockQuantity() < requestDto.getQuantity()) {
            throw new RuntimeException("Not enough stock available!");
        }

        // ۴. بررسی اینکه آیا کالا از قبل در سبد هست یا خیر
        Optional<CartItem> existingItem = cart.getItems().stream()
                .filter(item -> item.getProduct() != null && item.getProduct().getId().equals(product.getId()))
                .findFirst();

        if (existingItem.isPresent()) {
            existingItem.get().setQuantity(existingItem.get().getQuantity() + requestDto.getQuantity());
        } else {
            CartItem newItem = CartItem.builder()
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
        ShoppingCart cart = cartRepository.findByUserIdAndStatus(userId, CartStatus.CART_STATUS_ACTIVE)
                .orElseThrow(() -> new RuntimeException("Active cart not found!"));
        
        return cartMapper.toResponseDto(cart);
    }

    private ShoppingCart createNewCart(Long userId) {
        Users user = usersRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found!"));
        ShoppingCart cart = ShoppingCart.builder()
                .user(user)
                .status(CartStatus.CART_STATUS_ACTIVE)
                .build();
        return cartRepository.save(cart);
    }
}
