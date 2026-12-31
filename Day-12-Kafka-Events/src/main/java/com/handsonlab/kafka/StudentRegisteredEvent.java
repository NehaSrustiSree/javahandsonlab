package com.handsonlab.kafka;

import java.time.Instant;

public record StudentRegisteredEvent(String studentId, String studentName, Instant registeredAt) {
}
