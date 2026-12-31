package com.handsonlab.kafka;

import org.springframework.http.HttpStatus;
import org.springframework.kafka.support.SendResult;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/students")
public class StudentEventController {

    private final StudentEventPublisher publisher;

    public StudentEventController(StudentEventPublisher publisher) {
        this.publisher = publisher;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public CompletableFuture<SendResult<String, StudentRegisteredEvent>> register(
            @RequestBody StudentRegistrationRequest request
    ) {
        StudentRegisteredEvent event = new StudentRegisteredEvent(
                request.studentId(), request.studentName(), Instant.now());
        return publisher.publish(event);
    }
}
