package com.handsonlab.kafka;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaOperations;

import java.time.Instant;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class StudentEventPublisherTest {

    @Mock
    private KafkaOperations<String, StudentRegisteredEvent> kafkaTemplate;

    private StudentEventPublisher publisher;

    @BeforeEach
    void setUp() {
        publisher = new StudentEventPublisher(kafkaTemplate, "student-events");
    }

    @Test
    void publishesRegistrationEventUsingStudentIdAsKafkaKey() {
        StudentRegisteredEvent event = new StudentRegisteredEvent("STU-12", "Asha Rao", Instant.parse("2025-01-01T10:00:00Z"));

        publisher.publish(event);

        verify(kafkaTemplate).send("student-events", "STU-12", event);
    }
}
