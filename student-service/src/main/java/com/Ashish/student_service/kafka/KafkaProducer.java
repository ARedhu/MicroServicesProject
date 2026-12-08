package com.Ashish.student_service.kafka;

import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaProducer {

    private final KafkaTemplate<String, String> kafkaTemplate; // KafkaTemplate is a Spring Kafka class that simplifies publishing messages to Kafka.

    public void publishEvent(String key, String message) {
        kafkaTemplate.send("student-enrolled", key, message);
        // The send() method is asynchronous and returns a CompletableFuture<SendResult<K, V>>

    }
}
