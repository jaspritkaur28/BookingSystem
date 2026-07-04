package com.Project.BookingSystem.booking.kafka;

import com.Project.BookingSystem.booking.event.BookingCreatedEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishBookingCreatedEvent(
            BookingCreatedEvent event
    ) {

        kafkaTemplate.send(
                "booking-created",
                event
        );

        log.info("Booking event published {}", event);
    }
}
