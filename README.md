# LearnTrack – Student & Course Management System

## What is this project?

LearnTrack is a console based application I built using Core Java as part of my Airtribe
Java cohort. The idea is simple - an admin can manage students, courses and enrollments
all from a menu driven interface in the terminal.

There is no database or file storage. Everything lives in memory while the program is
running. The focus was not on building something production ready but on understanding
and applying Java fundamentals properly - things like OOP, collections, exception handling
and clean code structure.

The project has three main things you can manage:

- **Students** - add them, search by ID, update details, activate or deactivate
- **Courses** - add courses, set duration, activate or deactivate
- **Enrollments** - enroll a student into a course, mark as completed or cancel it

---

## Project Structure

```
LearnTrack/
├── README.md
├── docs/
│   ├── Setup_Instructions.md
│   ├── JVM_Basics.md
│   └── Design_Notes.md
└── src/
    └── com/
        └── airtribe/
            └── learntrack/
                ├── Main.java              (menu + entry point)
                ├── entity/                (Person, Student, Course, Enrollment)
                ├── repository/            (in-memory data storage)
                ├── service/               (business logic)
                ├── exception/             (custom exceptions)
                ├── util/                  (IdGenerator, InputValidator)
                ├── constants/             (MenuOptions, AppConstants)
                └── enums/                 (EnrollmentStatus)
```

---

## How to Compile

Open a terminal and navigate to the `src` folder inside the project:

```
cd path/to/LearnTrack/src
```

Then compile all the Java files in the correct order (dependencies first):

```
javac com/airtribe/learntrack/enums/*.java ^
      com/airtribe/learntrack/exception/*.java ^
      com/airtribe/learntrack/util/*.java ^
      com/airtribe/learntrack/entity/*.java ^
      com/airtribe/learntrack/repository/*.java ^
      com/airtribe/learntrack/service/*.java ^
      com/airtribe/learntrack/constants/*.java ^
      com/airtribe/learntrack/Main.java
```

If there are no errors nothing will be printed. That means it compiled successfully.

On Mac or Linux replace the `^` line continuation with `\` like this:

```
javac com/airtribe/learntrack/enums/*.java \
      com/airtribe/learntrack/exception/*.java \
      ...
```

---

## How to Run

After compiling, still inside the `src` folder, run:

```
java com.airtribe.learntrack.Main
```

You will see the welcome screen and the main menu:

```
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━
   Welcome to LearnTrack v1.0
   Student & Course Management System
━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━━

────────────────────────────────────────────
MAIN MENU
────────────────────────────────────────────
1. Student Management
2. Course Management
3. Enrollment Management
4. Exit
────────────────────────────────────────────
Enter your choice:
```

From here just type the number for the option you want and press Enter.

---

## Running in IntelliJ IDEA (Easier Way)

1. Open IntelliJ IDEA
2. Click `File` → `Open` and select the `LearnTrack` folder
3. Right click on `src` → `Mark Directory as` → `Sources Root`
4. Open `Main.java`
5. Right click anywhere in the file → `Run 'Main.main()'`

The console will open at the bottom of the screen and you can interact with the app there.

---

## Features

**Student Management**
- Add a new student with name, email and batch
- View all students in a formatted table
- Search for a student by their ID
- Update student details
- Deactivate a student (soft delete, does not remove data)
- Reactivate a deactivated student

**Course Management**
- Add a new course with name, description and duration
- View all courses
- Search for a course by ID
- Update course details
- Activate or deactivate a course

**Enrollment Management**
- Enroll a student into a course
- View all enrollments for a specific student
- View all enrollments for a specific course
- Mark an enrollment as completed
- Cancel an enrollment

---

## Error Handling

The app handles bad input without crashing. For example:
- If you type letters instead of a number in the menu it shows an error and asks again
- If you try to search for a student ID that does not exist it tells you clearly
- If you try to enroll a student who is inactive it blocks it with a message
- If you try to enroll a student in a course that does not exist it throws an error

---

## Tech Used

- Java 25 (OpenJDK Temurin)
- Pure Core Java - no frameworks, no external libraries
- IntelliJ IDEA as the IDE

---

## Class Diagram

```mermaid
classDiagram

    class Person {
        -int id
        -String firstName
        -String lastName
        -String email
        +getFullName() String
        +toString() String
    }

    class Student {
        -String batch
        -boolean active
        +display() void
        +toString() String
    }

    class Course {
        -int id
        -String courseName
        -String description
        -int durationInWeeks
        -boolean active
        +display() void
        +toString() String
    }

    class Enrollment {
        -int id
        -int studentId
        -int courseId
        -LocalDate enrollmentDate
        -EnrollmentStatus status
        +toString() String
    }

    class EnrollmentStatus {
        <<enumeration>>
        ACTIVE
        COMPLETED
        CANCELLED
    }

    class IdGenerator {
        <<utility>>
        -static int studentIdCounter
        -static int courseIdCounter
        -static int enrollmentIdCounter
        +static getNextStudentId() int
        +static getNextCourseId() int
        +static getNextEnrollmentId() int
    }

    class InputValidator {
        <<utility>>
        +static isValidEmail() boolean
        +static isNotEmpty() boolean
        +static isPositiveNumber() boolean
    }

    class EntityNotFoundException {
        <<exception>>
        +EntityNotFoundException(message)
    }

    class InvalidInputException {
        <<exception>>
        +InvalidInputException(message)
    }

    class StudentRepository {
        -List~Student~ students
        +save() void
        +findById() Student
        +findAll() List
        +update() void
        +delete() void
    }

    class CourseRepository {
        -List~Course~ courses
        +save() void
        +findById() Course
        +findAll() List
        +update() void
        +delete() void
    }

    class EnrollmentRepository {
        -List~Enrollment~ enrollments
        +save() void
        +findById() Enrollment
        +findAll() List
        +findByStudentId() List
        +findByCourseId() List
        +update() void
        +delete() void
    }

    class StudentService {
        -StudentRepository studentRepository
        +addStudent() Student
        +viewAllStudents() List
        +findStudentById() Student
        +deactivateStudent() void
        +activateStudent() void
        +updateStudent() void
        +deleteStudent() void
    }

    class CourseService {
        -CourseRepository courseRepository
        +addCourse() Course
        +viewAllCourses() List
        +findCourseById() Course
        +activateCourse() void
        +deactivateCourse() void
        +updateCourse() void
        +deleteCourse() void
    }

    class EnrollmentService {
        -EnrollmentRepository enrollmentRepository
        -StudentRepository studentRepository
        -CourseRepository courseRepository
        +enrollStudent() Enrollment
        +viewEnrollmentsByStudent() List
        +viewEnrollmentsByCourse() List
        +markEnrollmentCompleted() void
        +cancelEnrollment() void
    }

    class Main {
        -static StudentService studentService
        -static CourseService courseService
        -static EnrollmentService enrollmentService
        -static Scanner scanner
        +main() void
    }

    %% Inheritance
    Person <|-- Student : extends

    %% Enum usage
    Enrollment --> EnrollmentStatus : uses

    %% Repository stores entities
    StudentRepository "1" o-- "many" Student : stores
    CourseRepository "1" o-- "many" Course : stores
    EnrollmentRepository "1" o-- "many" Enrollment : stores

    %% Service uses Repository
    StudentService --> StudentRepository : uses
    CourseService --> CourseRepository : uses
    EnrollmentService --> EnrollmentRepository : uses
    EnrollmentService --> StudentRepository : uses
    EnrollmentService --> CourseRepository : uses

    %% Main uses Services
    Main --> StudentService : uses
    Main --> CourseService : uses
    Main --> EnrollmentService : uses

    %% Services use Utilities
    StudentService ..> IdGenerator : uses
    CourseService ..> IdGenerator : uses
    EnrollmentService ..> IdGenerator : uses
    StudentService ..> InputValidator : uses
    CourseService ..> InputValidator : uses

    %% Services throw Exceptions
    StudentService ..> EntityNotFoundException : throws
    StudentService ..> InvalidInputException : throws
    CourseService ..> InvalidInputException : throws
    EnrollmentService ..> EntityNotFoundException : throws
    EnrollmentService ..> InvalidInputException : throws
```
