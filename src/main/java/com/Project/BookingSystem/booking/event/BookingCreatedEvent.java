package com.Project.BookingSystem.booking.event;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingCreatedEvent {
  private long bookingId;
  private long userId;
  private long slotId;
}
