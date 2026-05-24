package com.example.ecommerce.dto.request;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class UserRequestDto {

    private String firstName;
    private String lastName;
    private UserRole userRole;
    private AddressRequestDto address;
}
