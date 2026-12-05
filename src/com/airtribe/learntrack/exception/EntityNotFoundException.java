package com.airtribe.learntrack.exception;

// Thrown when a student, course or enrollment id does not exist
public class EntityNotFoundException extends Exception {

    public EntityNotFoundException(String message) {
        super(message);
    }
}
