package com.Project.BookingSystem.waitlist.kafka;

import com.Project.BookingSystem.waitlist.event.WaitlistPromotedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class WaitlistPromotedConsumer {

    @KafkaListener(
            topics = "waitlist-promoted",
            groupId = "notification-group"
    )
    public void listen(WaitlistPromotedEvent event){

        log.info(
                "EMAIL SENT -> Waitlist Promoted. BookingId={}, UserId={}, SlotId={}",
                event.getBookingId(),
                event.getUserId(),
                event.getSlotId()
        );
    }
}
