package edu.ccrm.exception;

public class DuplicateEnrollmentException extends Exception { // Checked exception [cite: 84]
    public DuplicateEnrollmentException(String message) {
        super(message);
    }
}