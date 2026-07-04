package com.Project.BookingSystem.booking.kafka;

import com.Project.BookingSystem.booking.event.BookingCancelledEvent;
import com.Project.BookingSystem.waitlist.service.WaitlistService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingCancelledConsumer {
    private final WaitlistService waitlistService;


    @KafkaListener(
            topics = "booking-cancelled",
            groupId = "wishlist-group"
    )
    public void listen(BookingCancelledEvent event){
        log.info("Booking cancelled event received ={}",event);
        waitlistService.promoteNextUser(event.getSlotId());
    }
}
