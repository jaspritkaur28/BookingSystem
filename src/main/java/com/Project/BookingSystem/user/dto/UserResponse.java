package com.Project.BookingSystem.user.dto;

import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UserResponse {
    private long id;
    private String name;
    private String email;
    private LocalDateTime createAt;
}
