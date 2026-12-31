package com.handsonlab.kafka;

import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class MarksRegistrationHandler implements StudentRegistrationHandler {

    private final ConcurrentHashMap<String, StudentRegisteredEvent> registrations = new ConcurrentHashMap<>();

    @Override
    public void handle(StudentRegisteredEvent event) {
        registrations.put(event.studentId(), event);
    }

    public List<StudentRegisteredEvent> registrations() {
        return registrations.values().stream()
                .sorted(Comparator.comparing(StudentRegisteredEvent::studentId))
                .toList();
    }
}
