package com.handsonlab.kafka;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class StudentEventConsumer {

    private static final Logger logger = LoggerFactory.getLogger(StudentEventConsumer.class);
    private final StudentRegistrationHandler marksService;

    public StudentEventConsumer(StudentRegistrationHandler marksService) {
        this.marksService = marksService;
    }

    @KafkaListener(topics = "${student.events.topic}", groupId = "${spring.kafka.consumer.group-id}")
    public void consume(StudentRegisteredEvent event) {
        marksService.handle(event);
        logger.info("Received student registration: id={}, name={}, registeredAt={}",
                event.studentId(), event.studentName(), event.registeredAt());
    }
}
