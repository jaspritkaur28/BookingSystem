package com.Project.BookingSystem.slot.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SlotRequest {
    @NotNull(message="Start time is required")
    private LocalDateTime startTime;
    @NotNull(message ="End time is required")
    private LocalDateTime endTime;
    @NotNull(message="Capacity is required")
    @Min(value=1, message="Capacity must be greater than 0")
    private int capacity;
}
