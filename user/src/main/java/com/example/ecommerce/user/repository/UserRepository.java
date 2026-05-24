package com.example.ecommerce.user.repository;


import com.example.ecommerce.user.domain.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<com.example.ecommerce.user.domain.Users, Long> {
    Optional<Users> findByUsername(String username);
    boolean existsByUsername(String username);
}
