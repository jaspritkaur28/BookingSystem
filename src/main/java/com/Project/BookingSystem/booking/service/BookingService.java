package com.Project.BookingSystem.booking.service;

import com.Project.BookingSystem.booking.dto.BookingRequest;
import com.Project.BookingSystem.booking.dto.BookingResponse;

public interface BookingService {
    BookingResponse createBookingService(String idempotencyKey,BookingRequest bookingRequest);
    BookingResponse getBookingById(Long id);
    void cancelBooking(Long id);



}
