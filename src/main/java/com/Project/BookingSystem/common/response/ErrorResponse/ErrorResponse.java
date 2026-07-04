package com.Project.BookingSystem.common.response.ErrorResponse;

import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {
    private LocalDateTime dateTime;
    private String message;
    private int status;
    private String error;
//    private String path;
}
