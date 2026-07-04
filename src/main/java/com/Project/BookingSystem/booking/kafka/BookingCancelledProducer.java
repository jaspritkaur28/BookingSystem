package com.Project.BookingSystem.booking.kafka;

import com.Project.BookingSystem.booking.event.BookingCancelledEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingCancelledProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishBookingCancelledEvent(BookingCancelledEvent event) {

        kafkaTemplate.send(
                "booking-cancelled",
                event
        );

        log.info("Booking cancelled event published {}", event);
    }
}