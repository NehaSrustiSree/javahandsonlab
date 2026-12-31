package com.handsonlab.validation.exception;

public class InvalidMarksException extends RuntimeException {

    public InvalidMarksException() {
        super("Marks must be a finite value between 0 and 100");
    }
}
