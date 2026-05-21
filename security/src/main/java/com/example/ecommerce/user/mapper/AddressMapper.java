package com.example.ecommerce.user.mapper;

import com.example.ecommerce.dto.request.AddressRequestDto;
import com.example.ecommerce.dto.response.AddressResponseDto;
import com.example.ecommerce.user.domain.Address;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface AddressMapper {

    Address toEntity(AddressRequestDto request);
    AddressResponseDto toResponse(Address address);
}
