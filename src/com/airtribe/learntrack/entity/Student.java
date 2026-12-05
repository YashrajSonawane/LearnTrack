package com.airtribe.learntrack.entity;

// A Student IS A Person, plus a batch and an active flag
public class Student extends Person {

    private String batch;
    private boolean active;

    // Constructor 1: with email
    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email);   // Person sets id, names and email
        this.batch = batch;
        this.active = true;                      // new students are active
    }

    // Constructor 2: without email (constructor overloading)
    public Student(int id, String firstName, String lastName, String batch) {
        this(id, firstName, lastName, "Not provided", batch);
    }

    // Method overriding: a student's display name also shows the batch
    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " (Batch " + batch + ")";
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "ID: " + getId()
                + " | Name: " + getDisplayName()
                + " | Email: " + getEmail()
                + " | Status: " + (active ? "Active" : "Inactive");
    }
}
