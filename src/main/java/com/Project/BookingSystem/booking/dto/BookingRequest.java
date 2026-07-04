package com.Project.BookingSystem.booking.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class BookingRequest {
    @NotNull
    private Long userId;
    @NotNull
    private Long slotId;
}
