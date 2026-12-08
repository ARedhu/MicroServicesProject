package com.Ashish.course_service.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaConsumer {

    @KafkaListener(topics = "student-enrolled")
    public void consumeEvent(String message) {
        log.info("Received event: {}", message);
    }
}
