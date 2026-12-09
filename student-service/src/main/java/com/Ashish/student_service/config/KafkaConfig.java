package com.Ashish.student_service.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

//Create a Kafka topic, we can create multiple other topics in a single service.
@Configuration
public class KafkaConfig {

    @Bean
    public NewTopic studentEnrolledTopic() {
        return TopicBuilder.name("student-enrolled")
                .partitions(3) // 3-partitions doesn't mean these would be on 3-diff kafka servers/brokers.
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic studentEnrolledAvroTopic() {
        return TopicBuilder.name("student-enrolled-avro")
                .partitions(3)
                .replicas(1)
                .build();
    }
}
