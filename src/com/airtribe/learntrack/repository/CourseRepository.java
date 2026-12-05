package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;

import java.util.ArrayList;

// Stores courses in memory
public class CourseRepository {

    private ArrayList<Course> courses = new ArrayList<>();

    public void save(Course course) {
        courses.add(course);
    }

    public ArrayList<Course> findAll() {
        return courses;
    }

    // Returns null if no course has this id
    public Course findById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        return null;
    }
}
