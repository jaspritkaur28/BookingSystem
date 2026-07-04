package com.Project.BookingSystem.slot.dto;

import com.Project.BookingSystem.common.enums.SlotStatus;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SlotResponse implements Serializable {
    private static final long serialVersionUID = 1L;
    private Long id;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private int capacity;
    private int bookedCount;
    private SlotStatus status;
}
