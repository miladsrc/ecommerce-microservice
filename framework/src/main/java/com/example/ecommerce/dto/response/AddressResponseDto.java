package com.example.ecommerce.dto.response;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class AddressResponseDto {

    private Long id;
    private String zipCode;
    private String city;
    private LocalDateTime createDate;
    private LocalDateTime updateDate;
}
