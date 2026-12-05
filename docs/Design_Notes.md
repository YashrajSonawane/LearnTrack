# Design Notes

## Why ArrayList instead of an array?

An array has a **fixed size** that must be decided when it is created (`new Student[10]`). In LearnTrack we don't know how many students, courses or enrollments the admin will add.

`ArrayList` **grows automatically** when we call `add()`, and gives ready-made methods like `add`, `remove`, `size`, `isEmpty` and easy looping with for-each. With an array we would have to track the count ourselves and copy everything into a bigger array when it was full. That makes `ArrayList` the better choice for dynamic data.

Each repository class holds one list:
- `StudentRepository` → `ArrayList<Student>`
- `CourseRepository` → `ArrayList<Course>`
- `EnrollmentRepository` → `ArrayList<Enrollment>`

## Where static members are used and why

| Where | What | Why static |
| --- | --- | --- |
| `util/IdGenerator` | `private static int studentIdCounter`, `courseIdCounter`, `enrollmentIdCounter`, `trainerIdCounter` and `getNextStudentId()` etc. | There must be **one shared counter for the whole program**. If each object had its own counter, two students could get the same ID. |
| `util/InputValidator` | `requireNotEmpty`, `requireValidEmail`, `parseNumber` | These methods don't store any data; they only check a value. Making them static means we can call `InputValidator.requireValidEmail(email)` without creating an object. |
| `Main` | `main` method, the `Scanner` and the service objects | `main` must be static so the JVM can start the program without creating a `Main` object. The scanner and services are shared by all the static menu methods. |

Both utility classes have a **private constructor**, because nobody should create an `IdGenerator` or `InputValidator` object.

## Where inheritance is used and what we gained

```
Person (id, firstName, lastName, email, getDisplayName())
 ├── Student (+ batch, active)
 └── Trainer (+ expertise)
```

- **Reuse:** id, first name, last name, email and their getters/setters are written once in `Person` and shared by `Student` and `Trainer`.
- **`super` in constructors:** `Student` and `Trainer` call `super(id, firstName, lastName, email)` so `Person` sets the common fields.
- **Method overriding / polymorphism:** `Person.getDisplayName()` returns "First Last". `Student` overrides it to add the batch ("Yashraj Sonawane (Batch B1)") and `Trainer` overrides it to add the expertise. The same method call gives different output depending on the object.
- **Easy to extend:** adding a new person type later (e.g. `Mentor`) only needs the new fields.

## Other design decisions

- **Separation of concerns:** `Main` only shows menus, reads input and calls services. Services hold the rules. Repositories only store and find objects. Entities only hold data.
- **Constructor overloading:** `Student` has one constructor with email and one without. `Course` has a default and a parameterized constructor.
- **Method overloading:** `StudentService.addStudent(...)` exists with and without the email parameter.
- **Deactivate instead of delete:** students and courses are marked inactive so their enrollment history is kept.
- **Enrollment rules (my own decisions where the brief was open):**
  - The student and the course must both exist and be active.
  - A student can't have two ACTIVE enrollments in the same course.
  - Only an ACTIVE enrollment can be marked COMPLETED or CANCELLED.
- **Enum for enrollment status:** `EnrollmentStatus` (ACTIVE, COMPLETED, CANCELLED) prevents spelling mistakes that a String would allow.
- **Exceptions:** `EntityNotFoundException` for unknown IDs, and `InvalidInputException` for bad input. `Main` catches them and prints a friendly message, so the program never crashes on wrong input.
