package com.handsonlab.monolith.controller;

public record MarkRequest(Long studentId, Long courseId, double score) {
}
