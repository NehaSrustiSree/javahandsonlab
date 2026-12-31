package com.handsonlab.resilience;

public record CourseResponse(long courseId, String courseName, boolean fallback) {
}
