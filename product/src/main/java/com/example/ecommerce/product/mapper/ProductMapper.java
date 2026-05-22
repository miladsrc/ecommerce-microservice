package com.example.ecommerce.product.mapper;

import com.example.ecommerce.dto.request.ProductRequestDto;
import com.example.ecommerce.dto.request.ProductUpdateRequestDto;
import com.example.ecommerce.dto.response.ProductResponseDto;
import com.example.ecommerce.product.domain.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    Product toEntity(ProductRequestDto requestDto);
    ProductResponseDto toResponseDto(Product product);
    List<ProductResponseDto> toList(List<Product> products);
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "version", ignore = true)
    void updateProduct(ProductUpdateRequestDto productUpdateRequestDto,
                       @MappingTarget Product product);
}
