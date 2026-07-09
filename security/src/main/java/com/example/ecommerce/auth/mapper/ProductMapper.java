package com.example.ecommerce.auth.mapper;

import com.example.ecommerce.auth.domain.Product;
import com.example.ecommerce.dto.request.ProductRequestDto;
import com.example.ecommerce.dto.request.ProductUpdateRequestDto;
import com.example.ecommerce.dto.response.ProductResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    com.example.ecommerce.auth.domain.Product toEntity(ProductRequestDto requestDto);
    ProductResponseDto toResponseDto(com.example.ecommerce.auth.domain.Product product);
    List<ProductResponseDto> toList(List<com.example.ecommerce.auth.domain.Product> products);
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "version", ignore = true)
    void updateProduct(ProductUpdateRequestDto productUpdateRequestDto,
                       @MappingTarget Product product);
}
