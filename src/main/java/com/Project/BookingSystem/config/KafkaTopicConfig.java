package com.Project.BookingSystem.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class KafkaTopicConfig {

    @Bean
    public NewTopic bookingCreatedTopic() {
        return new NewTopic("booking-created", 1, (short) 1);
    }
     @Bean
    public NewTopic bookingBookedDLTTopic() {
        return new NewTopic("booking-created-dlt", 1, (short) 1);
    }

}
