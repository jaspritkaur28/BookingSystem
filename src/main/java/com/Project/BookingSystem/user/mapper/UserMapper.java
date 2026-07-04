package com.Project.BookingSystem.user.mapper;

import com.Project.BookingSystem.user.dto.UserRequest;
import com.Project.BookingSystem.user.dto.UserResponse;
import com.Project.BookingSystem.user.entity.User;
import org.mapstruct.Mapper;

@Mapper(
        componentModel = "spring"
)
public interface UserMapper {
    User toEntity(UserRequest userRequest);
    UserResponse toResponse(User user);
}
