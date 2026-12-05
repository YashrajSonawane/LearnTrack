package com.airtribe.learntrack.exception;

// Thrown when the user types something invalid (empty name, wrong email, text instead of a number...)
public class InvalidInputException extends Exception {

    public InvalidInputException(String message) {
        super(message);
    }
}
