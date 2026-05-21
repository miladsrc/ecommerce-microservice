package com.example.ecommerce.user.controller;

import com.example.ecommerce.dto.request.ProductRequestDto;
import com.example.ecommerce.dto.request.ProductUpdateRequestDto;
import com.example.ecommerce.dto.response.ProductResponseDto;
import com.example.ecommerce.user.domain.ProductCategory;
import com.example.ecommerce.user.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/products")
public class ProductController {

    private final ProductService productService;

    @GetMapping("{id}")
    public ResponseEntity<ProductResponseDto> findById(@PathVariable Long id){
        ProductResponseDto productResponseDto = productService.findById(id);
        return ResponseEntity.ok(productResponseDto);
    }

    @PostMapping
    public ResponseEntity<Void> save(@RequestBody ProductRequestDto productResponseDto){
        productService.save(productResponseDto);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<Void> update(@RequestBody ProductUpdateRequestDto productUpdateRequestDto){
        productService.updateProduct(productUpdateRequestDto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        productService.delete(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping
    public ResponseEntity<Page<ProductResponseDto>> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Double minPrice,
            @RequestParam(required = false) Double maxPrice,
            @RequestParam(required = false) ProductCategory category,
            Pageable pageable) {
        Page<ProductResponseDto> result = productService.searchProducts(name, minPrice, maxPrice, category, pageable);
        return ResponseEntity.ok(result);
    }

}
