package com.example.ecommerce.dto.request;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class UserUpdateRequestDto {

    private Long id;
    private String firstName;
    private String lastName;
    private UserRole userRole;
    private AddressRequestDto address;
}
