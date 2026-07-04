package com.Project.BookingSystem.config;

import org.apache.kafka.common.TopicPartition;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.ConsumerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;

@Configuration
public class KafkaRetryConfig {

    @Bean
    public DefaultErrorHandler defaultErrorHandler (KafkaTemplate<String,Object> kafkaTemplate) {
        DeadLetterPublishingRecoverer   recoverer= new DeadLetterPublishingRecoverer(
                kafkaTemplate,(record,e)-> new TopicPartition(
                        record.topic() +"-dlt",record.partition()
        ));
        FixedBackOff fixedBackOff = new FixedBackOff(2000L,3);
        return new DefaultErrorHandler(recoverer,fixedBackOff);
    }

}
