package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Student;

import java.util.ArrayList;

// Stores students in memory. Only saves and finds - no business rules here.
public class StudentRepository {

    private ArrayList<Student> students = new ArrayList<>();

    public void save(Student student) {
        students.add(student);
    }

    public ArrayList<Student> findAll() {
        return students;
    }

    // Returns null if no student has this id
    public Student findById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    public boolean delete(int id) {
        Student student = findById(id);
        if (student == null) {
            return false;
        }
        return students.remove(student);
    }
}
