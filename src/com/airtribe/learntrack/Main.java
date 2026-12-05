package com.airtribe.learntrack;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.entity.Trainer;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;

import java.util.ArrayList;
import java.util.Scanner;

// Menu & application entry point.
// Main only shows menus, reads input and calls the services. All rules live in the service classes.
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService(studentService, courseService);

    public static void main(String[] args) {
        System.out.println("Welcome to LearnTrack - Student & Course Management System");
        showTrainerOfTheDay();

        int choice;
        do {
            System.out.println();
            System.out.println("===== MAIN MENU =====");
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("0. Exit");
            choice = readNumber("Enter your choice: ");

            switch (choice) {
                case 1:
                    studentMenu();
                    break;
                case 2:
                    courseMenu();
                    break;
                case 3:
                    enrollmentMenu();
                    break;
                case 0:
                    System.out.println("Thank you for using LearnTrack. Bye!");
                    break;
                default:
                    System.out.println("Invalid option. Please choose 0-3.");
            }
        } while (choice != 0);
    }

    // ---------------- Student menu ----------------

    private static void studentMenu() {
        System.out.println();
        System.out.println("--- Student Management ---");
        System.out.println("1. Add new student");
        System.out.println("2. View all students");
        System.out.println("3. Search student by ID");
        System.out.println("4. Update student email and batch");
        System.out.println("5. Deactivate a student");
        System.out.println("0. Back");
        int choice = readNumber("Enter your choice: ");

        try {
            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    Student student = studentService.findStudentById(readNumber("Enter student ID: "));
                    System.out.println(student);
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    studentService.deactivateStudent(readNumber("Enter student ID to deactivate: "));
                    System.out.println("Student deactivated.");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addStudent() throws InvalidInputException {
        String firstName = readText("First name: ");
        String lastName = readText("Last name: ");
        String batch = readText("Batch: ");
        String email = readText("Email (press Enter to skip): ");

        Student student;
        if (email.isEmpty()) {
            student = studentService.addStudent(firstName, lastName, batch);
        } else {
            student = studentService.addStudent(firstName, lastName, email, batch);
        }
        System.out.println("Student added with ID " + student.getId() + ": " + student.getDisplayName());
    }

    private static void viewAllStudents() {
        ArrayList<Student> students = studentService.listStudents();
        if (students.isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void updateStudent() throws EntityNotFoundException, InvalidInputException {
        int id = readNumber("Enter student ID: ");
        studentService.findStudentById(id);          // check first, before asking for new values
        String email = readText("New email: ");
        String batch = readText("New batch: ");
        studentService.updateStudent(id, email, batch);
        System.out.println("Student updated.");
    }

    // ---------------- Course menu ----------------

    private static void courseMenu() {
        System.out.println();
        System.out.println("--- Course Management ---");
        System.out.println("1. Add new course");
        System.out.println("2. View all courses");
        System.out.println("3. Activate a course");
        System.out.println("4. Deactivate a course");
        System.out.println("0. Back");
        int choice = readNumber("Enter your choice: ");

        try {
            switch (choice) {
                case 1:
                    addCourse();
                    break;
                case 2:
                    viewAllCourses();
                    break;
                case 3:
                    courseService.activateCourse(readNumber("Enter course ID to activate: "));
                    System.out.println("Course activated.");
                    break;
                case 4:
                    courseService.deactivateCourse(readNumber("Enter course ID to deactivate: "));
                    System.out.println("Course deactivated.");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addCourse() throws InvalidInputException {
        String name = readText("Course name: ");
        String description = readText("Description: ");
        int weeks = readNumber("Duration in weeks: ");
        Course course = courseService.addCourse(name, description, weeks);
        System.out.println("Course added with ID " + course.getId() + ": " + course.getCourseName());
    }

    private static void viewAllCourses() {
        ArrayList<Course> courses = courseService.listCourses();
        if (courses.isEmpty()) {
            System.out.println("No courses yet.");
            return;
        }
        for (Course course : courses) {
            System.out.println(course);
        }
    }

    // ---------------- Enrollment menu ----------------

    private static void enrollmentMenu() {
        System.out.println();
        System.out.println("--- Enrollment Management ---");
        System.out.println("1. Enroll a student in a course");
        System.out.println("2. View enrollments for a student");
        System.out.println("3. Mark enrollment as completed");
        System.out.println("4. Mark enrollment as cancelled");
        System.out.println("0. Back");
        int choice = readNumber("Enter your choice: ");

        try {
            switch (choice) {
                case 1:
                    enrollStudent();
                    break;
                case 2:
                    viewEnrollmentsForStudent();
                    break;
                case 3:
                    enrollmentService.markCompleted(readNumber("Enter enrollment ID: "));
                    System.out.println("Enrollment marked as COMPLETED.");
                    break;
                case 4:
                    enrollmentService.markCancelled(readNumber("Enter enrollment ID: "));
                    System.out.println("Enrollment marked as CANCELLED.");
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void enrollStudent() throws EntityNotFoundException, InvalidInputException {
        int studentId = readNumber("Enter student ID: ");
        int courseId = readNumber("Enter course ID: ");
        Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
        System.out.println("Enrolled successfully. Enrollment ID: " + enrollment.getId());
    }

    private static void viewEnrollmentsForStudent() throws EntityNotFoundException {
        int studentId = readNumber("Enter student ID: ");
        ArrayList<Enrollment> enrollments = enrollmentService.getEnrollmentsForStudent(studentId);
        if (enrollments.isEmpty()) {
            System.out.println("This student has no enrollments.");
            return;
        }
        for (Enrollment enrollment : enrollments) {
            String courseName = courseService.findCourseById(enrollment.getCourseId()).getCourseName();
            System.out.println(enrollment + " | " + courseName);
        }
    }

    // ---------------- Helpers ----------------

    // Shows inheritance + polymorphism: a Trainer is a Person with its own getDisplayName()
    private static void showTrainerOfTheDay() {
        Trainer trainer = new Trainer(IdGenerator.getNextTrainerId(), "Yashraj", "Sonawane",
                "yashraj@learntrack.com", "Core Java");
        System.out.println("Today's trainer: " + trainer.getDisplayName());
    }

    // Keeps asking until the user types a valid number
    private static int readNumber(String prompt) {
        while (true) {
            String text = readText(prompt);
            try {
                return InputValidator.parseNumber(text);
            } catch (InvalidInputException e) {
                System.out.println("Error: " + e.getMessage() + " Please try again.");
            }
        }
    }

    private static String readText(String prompt) {
        System.out.print(prompt);
        if (!scanner.hasNextLine()) {          // input closed (e.g. Ctrl+D): exit cleanly
            System.out.println();
            System.out.println("Input closed. Bye!");
            System.exit(0);
        }
        return scanner.nextLine().trim();
    }
}
