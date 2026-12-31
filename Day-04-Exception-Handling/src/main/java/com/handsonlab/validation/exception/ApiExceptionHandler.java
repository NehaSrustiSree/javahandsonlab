package com.handsonlab.validation.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.stream.Collectors;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(StudentNotFoundException.class)
    public ProblemDetail handleNotFound(StudentNotFoundException exception) {
        return problem(HttpStatus.NOT_FOUND, "Student not found", exception.getMessage());
    }

    @ExceptionHandler(DuplicateStudentException.class)
    public ProblemDetail handleDuplicate(DuplicateStudentException exception) {
        return problem(HttpStatus.CONFLICT, "Duplicate student", exception.getMessage());
    }

    @ExceptionHandler(InvalidMarksException.class)
    public ProblemDetail handleInvalidMarks(InvalidMarksException exception) {
        return problem(HttpStatus.BAD_REQUEST, "Invalid marks", exception.getMessage());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handleValidation(MethodArgumentNotValidException exception) {
        String detail = exception.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getField() + ": " + error.getDefaultMessage())
                .collect(Collectors.joining("; "));
        return problem(HttpStatus.BAD_REQUEST, "Validation failed", detail);
    }

    private ProblemDetail problem(HttpStatus status, String title, String detail) {
        ProblemDetail problem = ProblemDetail.forStatusAndDetail(status, detail);
        problem.setTitle(title);
        return problem;
    }
}
