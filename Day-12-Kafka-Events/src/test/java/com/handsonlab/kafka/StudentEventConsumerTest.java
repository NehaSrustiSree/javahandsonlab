package com.handsonlab.kafka;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;

import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class StudentEventConsumerTest {

    @Mock
    private StudentRegistrationHandler marksService;

    @Test
    void forwardsRegistrationEventToMarksServiceHandler() {
        StudentRegisteredEvent event = new StudentRegisteredEvent(
                "STU-12", "Asha Rao", Instant.parse("2025-01-01T10:00:00Z"));

        new StudentEventConsumer(marksService).consume(event);

        verify(marksService).handle(event);
    }
}
