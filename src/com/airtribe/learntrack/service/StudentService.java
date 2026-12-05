package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;

// Business rules for students
public class StudentService {

    private StudentRepository studentRepository = new StudentRepository();

    // addStudent version 1: with email
    public Student addStudent(String firstName, String lastName, String email, String batch)
            throws InvalidInputException {
        validateNames(firstName, lastName, batch);
        InputValidator.requireValidEmail(email);
        Student student = new Student(IdGenerator.getNextStudentId(), firstName, lastName, email, batch);
        studentRepository.save(student);
        return student;
    }

    // addStudent version 2: without email (method overloading)
    public Student addStudent(String firstName, String lastName, String batch) throws InvalidInputException {
        validateNames(firstName, lastName, batch);
        Student student = new Student(IdGenerator.getNextStudentId(), firstName, lastName, batch);
        studentRepository.save(student);
        return student;
    }

    public ArrayList<Student> listStudents() {
        return studentRepository.findAll();
    }

    public Student findStudentById(int id) throws EntityNotFoundException {
        Student student = studentRepository.findById(id);
        if (student == null) {
            throw new EntityNotFoundException("Student with ID " + id + " not found.");
        }
        return student;
    }

    public void updateStudent(int id, String email, String batch)
            throws EntityNotFoundException, InvalidInputException {
        Student student = findStudentById(id);
        InputValidator.requireValidEmail(email);
        InputValidator.requireNotEmpty(batch, "Batch");
        student.setEmail(email);
        student.setBatch(batch);
    }

    // We don't delete students; we mark them inactive so their history stays
    public void deactivateStudent(int id) throws EntityNotFoundException {
        Student student = findStudentById(id);
        student.setActive(false);
    }

    // Permanently removes a student (kept for completeness; the menu uses deactivate)
    public void removeStudent(int id) throws EntityNotFoundException {
        if (!studentRepository.delete(id)) {
            throw new EntityNotFoundException("Student with ID " + id + " not found.");
        }
    }

    private void validateNames(String firstName, String lastName, String batch) throws InvalidInputException {
        InputValidator.requireNotEmpty(firstName, "First name");
        InputValidator.requireNotEmpty(lastName, "Last name");
        InputValidator.requireNotEmpty(batch, "Batch");
    }
}
