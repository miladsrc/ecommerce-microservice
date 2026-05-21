package com.example.ecommerce.dto.request;

import lombok.Data;

@Data
public class RegisterRequestDto {
    private String firstName;
    private String lastName;
    private String username;
    private String password;
}