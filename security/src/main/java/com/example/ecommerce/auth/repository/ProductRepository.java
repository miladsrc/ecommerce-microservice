package com.example.ecommerce.auth.repository;

import com.example.ecommerce.auth.domain.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<com.example.ecommerce.auth.domain.Product, Long>, JpaSpecificationExecutor<Product> {

    void deleteById(Long id);
}
