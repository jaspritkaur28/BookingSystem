package com.Project.BookingSystem.notification.kafka;

import com.Project.BookingSystem.booking.event.BookingCancelledEvent;
import com.Project.BookingSystem.booking.event.BookingCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NotificationConsumer {
    @KafkaListener(
            topics="booking-created",
            groupId = "notification-group"
    )
    public void handleBookingCreated(BookingCreatedEvent event){

//        log.info("Email sent -> BookingId={}, UserId={}, SlotId={}",
//                   event.getBookingId(),
//                   event.getSlotId(),
//                    event.getUserId()
//                );

//        Testing Retry for notification
        log.info("Trying to send email... BookingId={}", event.getBookingId());

        // Simulate email server failure
        throw new RuntimeException("SMTP Server Down");
    }
    @KafkaListener(
            topics="booking-cancelled",
            groupId = "notification-group"
    )
    public void handleBookingCancelled(BookingCancelledEvent event){
        log.info("EMAIL SENT -> Booking Cancelled. BookingId={}, UserId={}",
                event.getBookingId(),
                event.getUserId()
                );
    }
}
