package com.example.ecommerce.dto.response;

import lombok.Data;
import java.math.BigDecimal;
import java.util.List;

@Data
public class ShoppingCartResponseDto {
    private Long id;
    private Long userId;
    private List<CartItemResponseDto> items;
    private BigDecimal totalPrice; // محاسبه شده در سطح سرویس یا مپر
}

