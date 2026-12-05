# LearnTrack – Student & Course Management System

A menu-driven **Core Java** console application for managing **students**, **courses** and **enrollments**.
Data is stored in memory using `ArrayList` (no database).

## Features

| Area | What you can do |
| --- | --- |
| Students | Add (with or without email), view all, search by ID, update email/batch, deactivate |
| Courses | Add, view all, activate / deactivate |
| Enrollments | Enroll a student in a course, view a student's enrollments, mark as COMPLETED / CANCELLED |

Wrong input (invalid menu option, text instead of a number, empty name, invalid email, unknown ID) shows a clear message instead of crashing.

## Tech

Java 21 (works on JDK 17+) · no external libraries

## How to run

**IntelliJ IDEA:** open the `LearnTrack` folder → open `src/com/airtribe/learntrack/Main.java` → click ▶ Run.

**Terminal** (from the `LearnTrack` folder):

```bash
# macOS / Linux / Git Bash
javac -d out $(find src -name "*.java")
java -cp out com.airtribe.learntrack.Main
```

```powershell
# Windows PowerShell
javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out com.airtribe.learntrack.Main
```

## Project structure

```
src/com/airtribe/learntrack/
├── Main.java        Menu & application entry point
├── entity/          Person, Student, Trainer, Course, Enrollment
├── repository/      In-memory storage (ArrayList)
├── service/         Business rules
├── exception/       EntityNotFoundException, InvalidInputException
├── util/            IdGenerator, InputValidator
└── enums/           EnrollmentStatus
docs/                Setup_Instructions.md, JVM_Basics.md, Design_Notes.md
```

Every action follows the same path: **Main (menu) → Service (rules) → Repository (storage) → Entity (data)**

## Class diagram

GitHub draws these diagrams automatically from the code below.

### 1. Entities (data classes)

```mermaid
classDiagram
    direction TB

    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +getDisplayName() String
    }
    class Student {
        -String batch
        -boolean active
        +Student(id, firstName, lastName, email, batch)
        +Student(id, firstName, lastName, batch)
        +getDisplayName() String
    }
    class Trainer {
        -String expertise
        +getDisplayName() String
    }
    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
        +Course()
        +Course(id, courseName, description, durationInWeeks)
    }
    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -LocalDate enrollmentDate
        -EnrollmentStatus status
    }
    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }

    Person <|-- Student : extends
    Person <|-- Trainer : extends
    Student "1" <.. "*" Enrollment : studentId
    Course "1" <.. "*" Enrollment : courseId
    Enrollment --> EnrollmentStatus : status
```

### 2. Layers (how the classes work together)

```mermaid
classDiagram
    direction TB

    class Main {
        +main(String[] args)$
    }
    class StudentService {
        +addStudent(firstName, lastName, email, batch) Student
        +addStudent(firstName, lastName, batch) Student
        +findStudentById(int) Student
        +updateStudent(int, email, batch)
        +deactivateStudent(int)
        +listStudents() ArrayList~Student~
    }
    class CourseService {
        +addCourse(name, description, weeks) Course
        +findCourseById(int) Course
        +activateCourse(int)
        +deactivateCourse(int)
        +listCourses() ArrayList~Course~
    }
    class EnrollmentService {
        +enrollStudent(studentId, courseId) Enrollment
        +getEnrollmentsForStudent(int) ArrayList~Enrollment~
        +markCompleted(int)
        +markCancelled(int)
    }
    class StudentRepository {
        -ArrayList~Student~ students
        +save(Student)
        +findById(int) Student
        +findAll() ArrayList~Student~
    }
    class CourseRepository {
        -ArrayList~Course~ courses
        +save(Course)
        +findById(int) Course
        +findAll() ArrayList~Course~
    }
    class EnrollmentRepository {
        -ArrayList~Enrollment~ enrollments
        +save(Enrollment)
        +findById(int) Enrollment
        +findByStudentId(int) ArrayList~Enrollment~
    }
    class IdGenerator {
        -int studentIdCounter$
        -int courseIdCounter$
        -int enrollmentIdCounter$
        +getNextStudentId()$ int
        +getNextCourseId()$ int
        +getNextEnrollmentId()$ int
    }
    class InputValidator {
        +requireNotEmpty(String, String)$
        +requireValidEmail(String)$
        +parseNumber(String)$ int
    }
    class Exception
    class EntityNotFoundException
    class InvalidInputException

    Main --> StudentService
    Main --> CourseService
    Main --> EnrollmentService
    EnrollmentService --> StudentService : checks student
    EnrollmentService --> CourseService : checks course
    StudentService --> StudentRepository
    CourseService --> CourseRepository
    EnrollmentService --> EnrollmentRepository
    StudentService ..> IdGenerator : new ids
    StudentService ..> InputValidator : validates
    StudentService ..> EntityNotFoundException : throws
    Exception <|-- EntityNotFoundException : extends
    Exception <|-- InvalidInputException : extends
```

`CourseService` and `EnrollmentService` use `IdGenerator`, `InputValidator` and the exceptions the same way as `StudentService` (left out to keep the diagram readable).

**How to read it:**
- `<|--` **inheritance**: Student and Trainer extend Person; the custom exceptions extend Exception.
- `-->` **association**: a class uses another (Main → services → repositories).
- `..>` **dependency**: uses or refers to (Enrollment refers to a Student and a Course by id; `1` and `*` mean one student or course can have many enrollments).
- `-` private, `+` public, `$` static.

## OOP concepts used

| Concept | Where |
| --- | --- |
| Encapsulation | All entity fields are `private` with getters/setters |
| Inheritance | `Student` and `Trainer` extend `Person`, using `super(...)` |
| Polymorphism | `getDisplayName()` is overridden in `Student` and `Trainer` |
| Constructor overloading | `Student` with / without email; `Course` default + parameterized |
| Method overloading | `StudentService.addStudent(...)` with / without email |
| Static members | `IdGenerator` counters and methods, `InputValidator` helpers |
| Exception handling | Custom exceptions + `try-catch` in `Main` |

More detail in [`docs/Design_Notes.md`](docs/Design_Notes.md), [`docs/JVM_Basics.md`](docs/JVM_Basics.md) and [`docs/Setup_Instructions.md`](docs/Setup_Instructions.md).
