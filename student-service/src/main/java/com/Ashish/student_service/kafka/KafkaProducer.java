package com.Ashish.student_service.kafka;

import com.Ashish.events.StudentEnrolledEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class KafkaProducer {

    private final KafkaTemplate<Long, StudentEnrolledEvent> kafkaTemplate; // KafkaTemplate is a Spring Kafka class that simplifies publishing messages to Kafka.

    public void publishEvent(long key, String name) {

        //  kafkaTemplate.send("student-enrolled", key, message);
        // The send() method is asynchronous and returns a CompletableFuture<SendResult<K, V>>


        StudentEnrolledEvent event = StudentEnrolledEvent.newBuilder()
                                                .setStudentId(key)
                                                .setName(name)
                                                .build();

        kafkaTemplate.send("student-enrolled-avro", key, event);

    }
}
