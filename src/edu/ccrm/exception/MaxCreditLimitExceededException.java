package edu.ccrm.exception;

public class MaxCreditLimitExceededException extends Exception { // Checked exception [cite: 84]
    public MaxCreditLimitExceededException(String message) {
        super(message);
    }
}