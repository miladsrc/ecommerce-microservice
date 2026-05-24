package com.example.ecommerce.auth.mapper;

import com.example.ecommerce.dto.request.UserRequestDto;
import com.example.ecommerce.dto.request.UserUpdateRequestDto;
import com.example.ecommerce.dto.response.UserResponseDto;
import com.example.ecommerce.user.domain.Users;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import java.util.List;

@Mapper(componentModel = "spring", uses = AddressMapper.class)
public interface UserMapper {

    Users toEntity(UserRequestDto request);
    UserResponseDto toResponse(Users user);
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "version", ignore = true)
    void updateUser(UserUpdateRequestDto request,
                    @MappingTarget Users user);
    List<UserResponseDto> toResponseList(List<Users> users);
}
