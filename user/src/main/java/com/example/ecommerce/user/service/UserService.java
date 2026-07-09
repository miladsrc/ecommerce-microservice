package com.example.ecommerce.user.service;

import com.example.ecommerce.dto.request.UserUpdateRequestDto;
import com.example.ecommerce.dto.response.UserResponseDto;
import com.example.ecommerce.security.CustomUserDetails;
import com.example.ecommerce.user.mapper.UserMapper;
import com.example.ecommerce.user.repository.UserRepository;
import com.example.ecommerce.user.domain.Users;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public List<UserResponseDto> findAll(CustomUserDetails userDetails){
       List<com.example.ecommerce.user.domain.Users> userList = userRepository.findAll();
       return userMapper.toResponseList(userList);
    }

    public void update(UserUpdateRequestDto userUpdateRequestDto, CustomUserDetails userDetails) {
        boolean isAdmin = userDetails.getAuthorities().stream()
                .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));
        boolean isOwner = userUpdateRequestDto.getId().equals(userDetails.getId());

        if (isOwner || isAdmin) {
            com.example.ecommerce.user.domain.Users user = userRepository.findById(userUpdateRequestDto.getId())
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
