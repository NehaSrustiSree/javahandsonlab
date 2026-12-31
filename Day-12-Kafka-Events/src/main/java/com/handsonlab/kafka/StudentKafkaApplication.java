package com.handsonlab.kafka;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication
@EnableKafka
public class StudentKafkaApplication {
    public static void main(String[] args) {
        SpringApplication.run(StudentKafkaApplication.class, args);
    }
}
