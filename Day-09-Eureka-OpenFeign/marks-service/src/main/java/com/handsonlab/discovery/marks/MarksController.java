package com.handsonlab.discovery.marks;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MarksController {
    @GetMapping("/marks/health")
    public String health() {
        return "marks-service is available";
    }
}
