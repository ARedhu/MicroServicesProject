package com.Ashish.course_service.kafka;

import com.Ashish.events.StudentEnrolledEvent;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class KafkaConsumer {

//    @KafkaListener(topics = "student-enrolled")
//    public void consumeEvent(String message) {
//        log.info("Received event: {}", message);
//    }

    @KafkaListener(topics = "student-enrolled-avro")
    public void consumeEvent(ConsumerRecord<Long, StudentEnrolledEvent> record, Acknowledgment acknowledgment) {

        StudentEnrolledEvent event = record.value();

        System.out.println("Key: " + record.key());
        System.out.println("Student ID: " + event.getStudentId());
        System.out.println("Student Name: " + event.getName());

        acknowledgment.acknowledge();
    }
}
