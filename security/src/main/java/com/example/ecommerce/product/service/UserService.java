package com.example.ecommerce.product.service;

import com.example.ecommerce.dto.request.UserUpdateRequestDto;
import com.example.ecommerce.dto.response.UserResponseDto;
import com.example.ecommerce.security.CustomUserDetails;
import com.example.ecommerce.product.domain.Users;
import com.example.ecommerce.product.mapper.UserMapper;
import com.example.ecommerce.product.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public List<UserResponseDto> findAll(CustomUserDetails userDetails){
       List<Users> userList = userRepository.findAll();
       return userMapper.toResponseList(userList);
    }

    public void update(UserUpdateRequestDto userUpdateRequestDto, CustomUserDetails userDetails) {
        boolean isAdmin = userDetails.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        boolean isOwner = userUpdateRequestDto.getId().equals(userDetails.getId());

        if (isOwner || isAdmin) {
            Users user = userRepository.findById(userUpdateRequestDto.getId())
                    .orElseThrow(() -> new RuntimeException("user not found!"));
            userMapper.updateUser(userUpdateRequestDto, user);
            userRepository.save(user);
        } else {
            throw new RuntimeException("Access denied");
        }
    }


    public UserResponseDto findById(Long id){
        Users user = userRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("user not found!"));
        return userMapper.toResponse(user);
    }
}
