package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;

import java.util.ArrayList;

// Business rules for enrolling students in courses
public class EnrollmentService {

    private EnrollmentRepository enrollmentRepository = new EnrollmentRepository();
    private StudentService studentService;
    private CourseService courseService;

    // EnrollmentService needs the other two services to check that students and courses exist
    public EnrollmentService(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    public Enrollment enrollStudent(int studentId, int courseId)
            throws EntityNotFoundException, InvalidInputException {
        Student student = studentService.findStudentById(studentId);   // throws if not found
        Course course = courseService.findCourseById(courseId);        // throws if not found

        if (!student.isActive()) {
            throw new InvalidInputException("Student " + student.getDisplayName() + " is inactive.");
        }
        if (!course.isActive()) {
            throw new InvalidInputException("Course " + course.getCourseName() + " is inactive.");
        }
        if (isAlreadyEnrolled(studentId, courseId)) {
            throw new InvalidInputException("Student is already enrolled in this course.");
        }

        Enrollment enrollment = new Enrollment(IdGenerator.getNextEnrollmentId(), studentId, courseId);
        enrollmentRepository.save(enrollment);
        return enrollment;
    }

    public ArrayList<Enrollment> getEnrollmentsForStudent(int studentId) throws EntityNotFoundException {
        studentService.findStudentById(studentId);   // make sure the student exists
        return enrollmentRepository.findByStudentId(studentId);
    }

    public ArrayList<Enrollment> listEnrollments() {
        return enrollmentRepository.findAll();
    }

    public void markCompleted(int enrollmentId) throws EntityNotFoundException, InvalidInputException {
        updateStatus(enrollmentId, EnrollmentStatus.COMPLETED);
    }

    public void markCancelled(int enrollmentId) throws EntityNotFoundException, InvalidInputException {
        updateStatus(enrollmentId, EnrollmentStatus.CANCELLED);
    }

    private void updateStatus(int enrollmentId, EnrollmentStatus newStatus)
            throws EntityNotFoundException, InvalidInputException {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment with ID " + enrollmentId + " not found.");
        }
        if (enrollment.getStatus() != EnrollmentStatus.ACTIVE) {
            throw new InvalidInputException("Only ACTIVE enrollments can be changed. This one is "
                    + enrollment.getStatus() + ".");
        }
        enrollment.setStatus(newStatus);
    }

    // An ACTIVE enrollment for the same student and course already exists?
    private boolean isAlreadyEnrolled(int studentId, int courseId) {
        for (Enrollment enrollment : enrollmentRepository.findByStudentId(studentId)) {
            if (enrollment.getCourseId() == courseId && enrollment.getStatus() == EnrollmentStatus.ACTIVE) {
                return true;
            }
        }
        return false;
    }
}
