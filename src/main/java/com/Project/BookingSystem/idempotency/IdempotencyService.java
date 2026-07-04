package com.Project.BookingSystem.idempotency;

import com.Project.BookingSystem.booking.dto.BookingResponse;

public interface IdempotencyService {

    BookingResponse get(String key);
    void save(String key, BookingResponse bookingResponse);
}
