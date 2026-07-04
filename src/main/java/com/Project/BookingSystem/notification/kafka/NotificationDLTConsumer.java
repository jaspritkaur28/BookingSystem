package com.Project.BookingSystem.notification.kafka;

import com.Project.BookingSystem.booking.event.BookingCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class NotificationDLTConsumer {

    @KafkaListener(
            topics = "booking-created-dlt",
            groupId = "notification-dlt-group"
    )
    public void consumeDTL(BookingCreatedEvent event){
        log.error(
                "Email permanently failed. BookingId={}, UserId={}, SlotId={}",
                event.getBookingId(),
                event.getUserId(),
                event.getSlotId()
        );

    }
}
