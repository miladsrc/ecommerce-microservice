package com.example.ecommerce.product.mapper;

import com.example.ecommerce.auth.domain.Product;
import com.example.ecommerce.dto.response.CartItemResponseDto;
import com.example.ecommerce.dto.response.ShoppingCartResponseDto;
import com.example.ecommerce.auth.domain.CartItem;
import com.example.ecommerce.auth.domain.ShoppingCart;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;

@Mapper(componentModel = "spring")
public interface ShoppingCartMapper {

    @Mapping(target = "userId", source = "user.id")
    ShoppingCartResponseDto toResponseDto(ShoppingCart shoppingCart);

    @Mapping(target = "productId", source = "product.id")
    @Mapping(target = "productName", source = "product.productName")
    @Mapping(target = "unitPrice", source = "product.price")
    @Mapping(target = "available", source = "product", qualifiedByName = "checkAvailability")
    CartItemResponseDto toItemResponseDto(CartItem cartItem);

    @Named("checkAvailability")
    default boolean checkAvailability(Product product) {
        // اگر کالا به دلیل @Where در Hibernate به صورت null لود شود یا ناموجود باشد
        return product != null && product.isOnStock();
    }
}
