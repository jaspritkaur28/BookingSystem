package com.Project.BookingSystem.waitlist.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class WaitlistPromotedEvent {
    private Long bookingId;
    private Long userId;
    private Long slotId;
}
