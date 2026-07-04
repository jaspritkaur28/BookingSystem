package com.Project.BookingSystem.user.service;

import com.Project.BookingSystem.user.dto.UserRequest;
import com.Project.BookingSystem.user.dto.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse getUserById(Long id);
    List<UserResponse> getAllUsers();

    UserResponse createUser(UserRequest userRequest);
}
