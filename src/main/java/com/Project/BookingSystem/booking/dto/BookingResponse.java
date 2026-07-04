package com.Project.BookingSystem.booking.dto;

import com.Project.BookingSystem.common.enums.BookingStatus;
import lombok.*;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class BookingResponse {
    private Long bookingId;
    private Long userId;
    private Long slotId;
    private BookingStatus bookingStatus;

}
