package com.Project.BookingSystem.waitlist.kafka;

import com.Project.BookingSystem.waitlist.event.WaitlistPromotedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class WaitlistPromotedProducer {
    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publish(WaitlistPromotedEvent event){
      kafkaTemplate.send("WishList-Promoted", event);

      log.info("WishList Promoted event published{} ", event);
    }
}
