package com.handsonlab.marksservice;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Mark {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long markId;
    private Long studentId;
    private Long courseId;
    private double score;

    protected Mark() {
    }

    public Mark(Long studentId, Long courseId, double score) {
        this.studentId = studentId;
        this.courseId = courseId;
        this.score = score;
    }

    public Long getMarkId() { return markId; }
    public Long getStudentId() { return studentId; }
    public Long getCourseId() { return courseId; }
    public double getScore() { return score; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }
    public void setCourseId(Long courseId) { this.courseId = courseId; }
    public void setScore(double score) { this.score = score; }
}
