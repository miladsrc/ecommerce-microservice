package com.example.ecommerce.user.controller;

import com.example.ecommerce.dto.request.UserRequestDto;
import com.example.ecommerce.dto.request.UserUpdateRequestDto;
import com.example.ecommerce.dto.response.UserResponseDto;
import com.example.ecommerce.security.CustomUserDetails;
import com.example.ecommerce.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/user")
public class UserController {

    private final UserService userService;


    @GetMapping
    public ResponseEntity<List<UserResponseDto>> getAllUsers(@AuthenticationPrincipal CustomUserDetails userDetails){

        return ResponseEntity.ok(userService.findAll(userDetails));
    }

    @PutMapping("update")
    public ResponseEntity<Void> update(@RequestBody UserUpdateRequestDto request,
                                       @AuthenticationPrincipal CustomUserDetails userDetails){
        userService.update(request, userDetails);
        return ResponseEntity.ok().build();
    }
}
