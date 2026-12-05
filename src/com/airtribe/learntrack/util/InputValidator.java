package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

// Small reusable checks for user input
public class InputValidator {

    private InputValidator() {
    }

    public static void requireNotEmpty(String value, String fieldName) throws InvalidInputException {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(fieldName + " cannot be empty.");
        }
    }

    // A simple email check: something@something.something
    public static void requireValidEmail(String email) throws InvalidInputException {
        requireNotEmpty(email, "Email");
        if (!email.contains("@") || !email.contains(".") || email.indexOf("@") == 0) {
            throw new InvalidInputException("Email '" + email + "' is not valid.");
        }
    }

    public static void requirePositive(int value, String fieldName) throws InvalidInputException {
        if (value <= 0) {
            throw new InvalidInputException(fieldName + " must be greater than 0.");
        }
    }

    // Converts text to a number; throws a friendly error instead of crashing
    public static int parseNumber(String text) throws InvalidInputException {
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException e) {
            throw new InvalidInputException("'" + text + "' is not a valid number.");
        }
    }
}
