package com.example.ecommerce.product.controller;

import com.example.ecommerce.dto.request.CartItemRequestDto;
import com.example.ecommerce.dto.response.ShoppingCartResponseDto;
import com.example.ecommerce.security.CustomUserDetails;
import com.example.ecommerce.product.service.ShoppingCartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/carts")
public class ShoppingCartController {

    private final ShoppingCartService cartService;

    @GetMapping("/active")
    public ResponseEntity<ShoppingCartResponseDto> getActiveCart(
            @AuthenticationPrincipal CustomUserDetails userDetails) {

        Long userId = userDetails.getId();
        return ResponseEntity.ok(cartService.getActiveCart(userId));
    }

    @PostMapping("/items")
    public ResponseEntity<Void> addItem(
            @AuthenticationPrincipal CustomUserDetails userDetails,
            @RequestBody CartItemRequestDto requestDto) {

        Long userId = userDetails.getId();
        cartService.addItemToCart(userId, requestDto);
        return ResponseEntity.ok().build();
    }
}
