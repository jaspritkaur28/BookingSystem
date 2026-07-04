package com.Project.BookingSystem.exception;

import com.Project.BookingSystem.common.response.ErrorResponse.ErrorResponse;
import jakarta.validation.ValidationException;
import org.apache.kafka.common.security.oauthbearer.internals.secured.ValidateException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.ResourceBundle;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusinessException(BusinessException e) {
       ErrorResponse errorResponse = ErrorResponse.builder()
                .dateTime(LocalDateTime.now())
                .message(e.getMessage())
                .status(HttpStatus.BAD_REQUEST.value())
                .error("Business Error")
                .build();

       return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorResponse> handleException(MethodArgumentNotValidException e) {
        String errorMessage = e.getBindingResult().getFieldErrors().get(0).getDefaultMessage();
        ErrorResponse errorResponse= ErrorResponse.builder()
                .dateTime(LocalDateTime.now())
                .message(errorMessage)
                .status(HttpStatus.BAD_REQUEST.value())
                .error("Validation Error")
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleValidationException(ResourceNotFoundException e) {
        ErrorResponse errorResponse=ErrorResponse.builder()
                .dateTime(LocalDateTime.now())
                .message(e.getMessage())
                .status(HttpStatus.BAD_REQUEST.value())
                .error("ResourceNotFoundException")
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorResponse);
    }

}
