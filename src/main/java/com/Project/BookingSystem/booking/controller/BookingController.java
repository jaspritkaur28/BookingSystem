package com.Project.BookingSystem.booking.controller;

import com.Project.BookingSystem.booking.dto.BookingRequest;
import com.Project.BookingSystem.booking.dto.BookingResponse;
import com.Project.BookingSystem.booking.event.BookingCreatedEvent;
import com.Project.BookingSystem.booking.kafka.BookingEventProducer;
import com.Project.BookingSystem.booking.service.BookingService;
import com.Project.BookingSystem.common.response.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/booking")
public class BookingController {

    private final BookingService bookingService;
    private final BookingEventProducer bookingEventProducer;

    @PostMapping
    public ApiResponse<BookingResponse> createBooking(
            @RequestHeader("Idempotency-Key") String idempotencyKey,
            @Valid @RequestBody BookingRequest bookingRequest) {
        return ApiResponse.<BookingResponse>builder()
                .success(true)
                .message("Booking created successfully")
                .data(bookingService.createBookingService(idempotencyKey,bookingRequest))
                .build();

    }

    @GetMapping("/{id}")
    public ApiResponse<BookingResponse> getBookingById(@PathVariable Long id) {
     return ApiResponse.<BookingResponse>builder()
             .success(true)
             .message("Booking details fetched successfully")
             .data(bookingService.getBookingById(id))
             .build();
    }

    @PatchMapping("/{id}/cancel")
    public ApiResponse<String> bookingCancel(@PathVariable Long id) {
        bookingService.cancelBooking(id);
        return ApiResponse.<String>builder()
                .success(true)
                .message("Booking Cancelled successfully")
                .data("SUCCESS")
                .build();
    }
    @GetMapping("/test-kafka")
    public String testKafka() {

        BookingCreatedEvent event =
                new BookingCreatedEvent(1L, 100L, 200L);

        bookingEventProducer.publishBookingCreatedEvent(event);

        return "Kafka Event Sent";
    }
}
