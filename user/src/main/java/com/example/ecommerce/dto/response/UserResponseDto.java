package com.example.ecommerce.dto.response;

import com.example.ecommerce.product.domain.UserRole;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class UserResponseDto {

    private String firstName;
    private String lastName;
    private UserRole userRole;
    private AddressResponseDto address;
    private LocalDateTime createDate;
    private LocalDateTime updateDate;
}
