package com.example.ecommerce.product.service;

import com.example.ecommerce.dto.request.ProductRequestDto;
import com.example.ecommerce.dto.request.ProductUpdateRequestDto;
import com.example.ecommerce.dto.response.ProductResponseDto;
import com.example.ecommerce.product.domain.Product;
import com.example.ecommerce.product.domain.ProductCategory;
import com.example.ecommerce.product.domain.search.ProductSpecification;
import com.example.ecommerce.product.mapper.ProductMapper;
import com.example.ecommerce.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public void save(ProductRequestDto productRequestDto){
        Product product = productMapper.toEntity(productRequestDto);
        productRepository.save(product);
    }

    public ProductResponseDto findById(Long id){
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("product not found!"));
        return productMapper.toResponseDto(product);
    }

    public void updateProduct(ProductUpdateRequestDto productUpdateRequestDto){
        Product product = productRepository.findById(productUpdateRequestDto.getId())
                        .orElseThrow(()-> new RuntimeException("product not found!"));
        productMapper.updateProduct(productUpdateRequestDto, product);
        productRepository.save(product);
    }

    public void delete(Long id){
        Product product = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("product not found!"));
        productRepository.deleteById(id);
    }

    public Page<ProductResponseDto> searchProducts(String name, Double minPrice,
                                                   Double maxPrice,
                                                   ProductCategory productCategory,
                                                   Pageable pageable) {
        Specification<Product> spec = ProductSpecification.filterBy(name, minPrice, maxPrice, productCategory);
        Page<Product> products = productRepository.findAll(spec, pageable);
        return products.map(productMapper::toResponseDto);
    }
}
