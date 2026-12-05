package com.airtribe.learntrack.util;

// Gives every new object a unique id.
// The counters are static: there is ONE counter for the whole program, shared by everyone.
public class IdGenerator {

    private static int studentIdCounter = 1;
    private static int trainerIdCounter = 1;
    private static int courseIdCounter = 1;
    private static int enrollmentIdCounter = 1;

    // private constructor: nobody needs to create an IdGenerator object, we only call its static methods
    private IdGenerator() {
    }

    public static int getNextStudentId() {
        return studentIdCounter++;
    }

    public static int getNextTrainerId() {
        return trainerIdCounter++;
    }

    public static int getNextCourseId() {
        return courseIdCounter++;
    }

    public static int getNextEnrollmentId() {
        return enrollmentIdCounter++;
    }
}
