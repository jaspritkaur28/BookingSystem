package com.Project.BookingSystem.user.controller;


import com.Project.BookingSystem.common.response.ApiResponse;
import com.Project.BookingSystem.user.dto.UserRequest;
import com.Project.BookingSystem.user.dto.UserResponse;
import com.Project.BookingSystem.user.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.kafka.shaded.com.google.protobuf.Api;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ApiResponse<UserResponse> createuser(@Valid @RequestBody UserRequest request){
        return ApiResponse.<UserResponse>builder()
                .success(true)
                .message("user created successfully")
                .data(userService.createUser(request))
                .build();
    }

    @GetMapping("/{id}")
    public ApiResponse<UserResponse> getUser(@PathVariable Long id){
        return ApiResponse.<UserResponse>builder()
                .success(true)
                .message("user Fetched successfully")
                .data(userService.getUserById(id))
                .build();

    }

    @GetMapping
    public ApiResponse<List<UserResponse>> getAllUsers(){
        return ApiResponse.<List<UserResponse>>builder()
                .success(true)
                .message("Users fetched successfully")
                .data(userService.getAllUsers())
                .build();
    }

}
