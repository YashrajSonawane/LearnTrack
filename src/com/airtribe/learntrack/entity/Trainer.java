package com.airtribe.learntrack.entity;

// A Trainer IS A Person too (optional class, used to show inheritance)
public class Trainer extends Person {

    private String expertise;

    public Trainer(int id, String firstName, String lastName, String email, String expertise) {
        super(id, firstName, lastName, email);
        this.expertise = expertise;
    }

    // Method overriding: a trainer's display name shows the expertise
    @Override
    public String getDisplayName() {
        return "Trainer " + super.getDisplayName() + " - " + expertise;
    }

    public String getExpertise() {
        return expertise;
    }

    public void setExpertise(String expertise) {
        this.expertise = expertise;
    }
}
