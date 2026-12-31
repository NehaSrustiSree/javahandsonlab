package com.handsonlab.kafka;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaOperations;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class StudentEventPublisher {

    private final KafkaOperations<String, StudentRegisteredEvent> kafkaTemplate;
    private final String topic;

    public StudentEventPublisher(
            KafkaOperations<String, StudentRegisteredEvent> kafkaTemplate,
            @Value("${student.events.topic}") String topic
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.topic = topic;
    }

    public CompletableFuture<SendResult<String, StudentRegisteredEvent>> publish(StudentRegisteredEvent event) {
        return kafkaTemplate.send(topic, event.studentId(), event);
    }
}
