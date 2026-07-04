package com.Project.BookingSystem.booking.kafka;


import com.Project.BookingSystem.booking.event.BookingCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class BookingEventConsumer {
    @KafkaListener(
            topics = "booking-created",
            groupId="booking-group-v2"
    )
    public void listen(BookingCreatedEvent bookingCreatedEvent) {
        log.info("Booking Event Received -> BookingId={}, UserId={}, SlotId={}",
                bookingCreatedEvent.getBookingId(),
                bookingCreatedEvent.getUserId(),
                bookingCreatedEvent.getSlotId());
    }
}
