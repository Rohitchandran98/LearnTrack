package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.constants.MenuOptions;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;


public class Main {

    // Services
    private static StudentService studentService;
    private static CourseService courseService;
    private static EnrollmentService enrollmentService;

    // Scanner for input
    private static Scanner scanner;

    public static void main(String[] args) {
        // Initialize services
        initializeServices();

        // Initialize scanner
        scanner = new Scanner(System.in);

        // Display welcome message
        displayWelcomeScreen();

        // Main application loop
        boolean running = true;
        while (running) {
            try {
                displayMainMenu();
                int choice = getIntInput();
                scanner.nextLine();  // Clear buffer

                running = processMainMenuChoice(choice);

            } catch (InputMismatchException e) {
                System.out.println("\n Invalid input! Please enter a number.");
                scanner.nextLine();  // Clear invalid input
            } catch (Exception e) {
                System.out.println("\n An error occurred: " + e.getMessage());
            }
        }

        // Display goodbye message
        displayGoodbyeScreen();

        // Close scanner
        scanner.close();
    }


    private static void initializeServices() {
        // Create ONE shared repository for each entity
        // All services use the SAME repository so data is consistent
        StudentRepository studentRepo = new StudentRepository();
        CourseRepository courseRepo = new CourseRepository();

        studentService = new StudentService(studentRepo);
        courseService = new CourseService(courseRepo);
        enrollmentService = new EnrollmentService(studentRepo, courseRepo);
    }


    private static void displayWelcomeScreen() {
        System.out.println("\n" + AppConstants.DIVIDER);
        System.out.println("   " + AppConstants.WELCOME_MESSAGE);
        System.out.println("   Student & Course Management System");
        System.out.println(AppConstants.DIVIDER + "\n");
    }


    private static void displayGoodbyeScreen() {
        System.out.println("\n" + AppConstants.DIVIDER);
        System.out.println("   " + AppConstants.GOODBYE_MESSAGE);
        System.out.println(AppConstants.DIVIDER + "\n");
    }


    private static void displayMainMenu() {
        System.out.println("\n" + AppConstants.SEPARATOR);
        System.out.println("MAIN MENU");
        System.out.println(AppConstants.SEPARATOR);
        System.out.println("1. Student Management");
        System.out.println("2. Course Management");
        System.out.println("3. Enrollment Management");
        System.out.println("4. Exit");
        System.out.println(AppConstants.SEPARATOR);
        System.out.print("Enter your choice: ");
    }


    private static boolean processMainMenuChoice(int choice) {
        switch (choice) {
            case MenuOptions.STUDENT_MENU:
                handleStudentMenu();
                return true;
            case MenuOptions.COURSE_MENU:
                handleCourseMenu();
                return true;
            case MenuOptions.ENROLLMENT_MENU:
                handleEnrollmentMenu();
                return true;
            case MenuOptions.EXIT:
                return false;
            default:
                System.out.println("\n" + AppConstants.INVALID_CHOICE_MESSAGE);
                return true;
        }
    }

    // ========== STUDENT MENU ==========


    private static void handleStudentMenu() {
        boolean inStudentMenu = true;
        while (inStudentMenu) {
            try {
                displayStudentMenu();
                int choice = getIntInput();
                scanner.nextLine();  // Clear buffer

                inStudentMenu = processStudentMenuChoice(choice);

            } catch (InputMismatchException e) {
                System.out.println("\n Invalid input! Please enter a number.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("\n Error: " + e.getMessage());
            }
        }
    }


    private static void displayStudentMenu() {
        System.out.println("\n" + AppConstants.SEPARATOR);
        System.out.println("STUDENT MANAGEMENT");
        System.out.println(AppConstants.SEPARATOR);
        System.out.println("1. Add New Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Deactivate Student");
        System.out.println("6. Activate Student");
        System.out.println("7. Delete Student");
        System.out.println("0. Back to Main Menu");
        System.out.println(AppConstants.SEPARATOR);
        System.out.print("Enter your choice: ");
    }


    private static boolean processStudentMenuChoice(int choice) {
        switch (choice) {
            case MenuOptions.ADD_STUDENT:
                handleAddStudent();
                return true;
            case MenuOptions.VIEW_ALL_STUDENTS:
                handleViewAllStudents();
                return true;
            case MenuOptions.SEARCH_STUDENT:
                handleSearchStudent();
                return true;
            case MenuOptions.UPDATE_STUDENT:
                handleUpdateStudent();
                return true;
            case MenuOptions.DEACTIVATE_STUDENT:
                handleDeactivateStudent();
                return true;
            case MenuOptions.ACTIVATE_STUDENT:
                handleActivateStudent();
                return true;
            case MenuOptions.DELETE_STUDENT:
                handleDeleteStudent();
                return true;
            case MenuOptions.BACK_TO_MAIN:
                return false;
            default:
                System.out.println("\n" + AppConstants.INVALID_CHOICE_MESSAGE);
                return true;
        }
    }


    private static void handleAddStudent() {
        try {
            System.out.println("\n--- Add New Student ---");

            System.out.print("Enter First Name: ");
            String firstName = scanner.nextLine().trim();

            System.out.print("Enter Last Name: ");
            String lastName = scanner.nextLine().trim();

            System.out.print("Enter Email: ");
            String email = scanner.nextLine().trim();

            System.out.print("Enter Batch: ");
            String batch = scanner.nextLine().trim();

            Student student = studentService.addStudent(firstName, lastName, email, batch);

            System.out.println("\n Student added successfully!");
            student.display();

        } catch (InvalidInputException e) {
            System.out.println("\n Validation Error: " + e.getMessage());
        }
    }


    private static void handleViewAllStudents() {
        List<Student> students = studentService.viewAllStudents();

        if (students.isEmpty()) {
            System.out.println("\n No students found.");
            return;
        }

        System.out.println("\n--- All Students (" + students.size() + ") ---");
        System.out.println(AppConstants.DIVIDER);
        System.out.printf("%-5s %-20s %-30s %-15s %-10s%n",
                "ID", "Name", "Email", "Batch", "Status");
        System.out.println(AppConstants.DIVIDER);

        for (Student student : students) {
            System.out.printf("%-5d %-20s %-30s %-15s %-10s%n",
                    student.getId(),
                    student.getFullName(),
                    student.getEmail(),
                    student.getBatch(),
                    student.isActive() ? "Active" : "Inactive");
        }
        System.out.println(AppConstants.DIVIDER);
    }


    private static void handleSearchStudent() {
        try {
            System.out.print("\nEnter Student ID: ");
            int id = getIntInput();
            scanner.nextLine();

            Student student = studentService.findStudentById(id);

            System.out.println("\n Student found:");
            student.display();

        } catch (EntityNotFoundException e) {
            System.out.println("\n " + e.getMessage());
        }
    }


    private static void handleUpdateStudent() {
        try {
            System.out.print("\nEnter Student ID to update: ");
            int id = getIntInput();
            scanner.nextLine();

            // Check if student exists
            Student existingStudent = studentService.findStudentById(id);
            System.out.println("\nCurrent details:");
            existingStudent.display();

            System.out.println("\nEnter new details:");
            System.out.print("First Name: ");
            String firstName = scanner.nextLine().trim();

            System.out.print("Last Name: ");
            String lastName = scanner.nextLine().trim();

            System.out.print("Email: ");
            String email = scanner.nextLine().trim();

            System.out.print("Batch: ");
            String batch = scanner.nextLine().trim();

            studentService.updateStudent(id, firstName, lastName, email, batch);

            System.out.println("\n Student updated successfully!");

        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("\n " + e.getMessage());
        }
    }


    private static void handleDeactivateStudent() {
        try {
            System.out.print("\nEnter Student ID to deactivate: ");
            int id = getIntInput();
            scanner.nextLine();

            studentService.deactivateStudent(id);
            System.out.println("\n Student deactivated successfully!");

        } catch (EntityNotFoundException e) {
            System.out.println("\n " + e.getMessage());
        }
    }


    private static void handleActivateStudent() {
        try {
            System.out.print("\nEnter Student ID to activate: ");
            int id = getIntInput();
            scanner.nextLine();

            studentService.activateStudent(id);
            System.out.println("\n Student activated successfully!");

        } catch (EntityNotFoundException e) {
            System.out.println("\n " + e.getMessage());
        }
    }


    private static void handleDeleteStudent() {
        try {
            System.out.print("\nEnter Student ID to delete: ");
            int id = getIntInput();
            scanner.nextLine();

            System.out.print("Are you sure? (yes/no): ");
            String confirm = scanner.nextLine().trim().toLowerCase();

            if (confirm.equals("yes")) {
                studentService.deleteStudent(id);
                System.out.println("\n Student deleted successfully!");
            } else {
                System.out.println("\n Deletion cancelled.");
            }

        } catch (EntityNotFoundException e) {
            System.out.println("\n " + e.getMessage());
        }
    }

    // ========== COURSE MENU ==========


    private static void handleCourseMenu() {
        boolean inCourseMenu = true;
        while (inCourseMenu) {
            try {
                displayCourseMenu();
                int choice = getIntInput();
                scanner.nextLine();

                inCourseMenu = processCourseMenuChoice(choice);

            } catch (InputMismatchException e) {
                System.out.println("\n Invalid input! Please enter a number.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("\n Error: " + e.getMessage());
            }
        }
    }


    private static void displayCourseMenu() {
        System.out.println("\n" + AppConstants.SEPARATOR);
        System.out.println("COURSE MANAGEMENT");
        System.out.println(AppConstants.SEPARATOR);
        System.out.println("1. Add New Course");
        System.out.println("2. View All Courses");
        System.out.println("3. Search Course by ID");
        System.out.println("4. Update Course");
        System.out.println("5. Activate Course");
        System.out.println("6. Deactivate Course");
        System.out.println("7. Delete Course");
        System.out.println("0. Back to Main Menu");
        System.out.println(AppConstants.SEPARATOR);
        System.out.print("Enter your choice: ");
    }


    private static boolean processCourseMenuChoice(int choice) {
        switch (choice) {
            case MenuOptions.ADD_COURSE:
                handleAddCourse();
                return true;
            case MenuOptions.VIEW_ALL_COURSES:
                handleViewAllCourses();
                return true;
            case MenuOptions.SEARCH_COURSE:
                handleSearchCourse();
                return true;
            case MenuOptions.UPDATE_COURSE:
                handleUpdateCourse();
                return true;
            case MenuOptions.ACTIVATE_COURSE:
                handleActivateCourse();
                return true;
            case MenuOptions.DEACTIVATE_COURSE:
                handleDeactivateCourse();
                return true;
            case MenuOptions.DELETE_COURSE:
                handleDeleteCourse();
                return true;
            case MenuOptions.BACK_TO_MAIN:
                return false;
            default:
                System.out.println("\n" + AppConstants.INVALID_CHOICE_MESSAGE);
                return true;
        }
    }


    private static void handleAddCourse() {
        try {
            System.out.println("\n--- Add New Course ---");

            System.out.print("Enter Course Name: ");
            String courseName = scanner.nextLine().trim();

            System.out.print("Enter Description: ");
            String description = scanner.nextLine().trim();

            System.out.print("Enter Duration (in weeks): ");
            int duration = getIntInput();
            scanner.nextLine();

            Course course = courseService.addCourse(courseName, description, duration);

            System.out.println("\n Course added successfully!");
            course.display();

        } catch (InvalidInputException e) {
            System.out.println("\n Validation Error: " + e.getMessage());
        }
    }

    private static void handleViewAllCourses() {
        List<Course> courses = courseService.viewAllCourses();

        if (courses.isEmpty()) {
            System.out.println("\n No courses found.");
            return;
        }

        System.out.println("\n--- All Courses (" + courses.size() + ") ---");
        System.out.println(AppConstants.DIVIDER);
        System.out.printf("%-5s %-30s %-15s %-10s%n",
                "ID", "Course Name", "Duration", "Status");
        System.out.println(AppConstants.DIVIDER);

        for (Course course : courses) {
            System.out.printf("%-5d %-30s %-15s %-10s%n",
                    course.getId(),
                    course.getCourseName(),
                    course.getDurationInWeeks() + " weeks",
                    course.isActive() ? "Active" : "Inactive");
        }
        System.out.println(AppConstants.DIVIDER);
    }


    private static void handleSearchCourse() {
        try {
            System.out.print("\nEnter Course ID: ");
            int id = getIntInput();
            scanner.nextLine();

            Course course = courseService.findCourseById(id);

            System.out.println("\n Course found:");
            course.display();

        } catch (EntityNotFoundException e) {
            System.out.println("\n " + e.getMessage());
        }
    }


    private static void handleUpdateCourse() {
        try {
            System.out.print("\nEnter Course ID to update: ");
            int id = getIntInput();
            scanner.nextLine();

            Course existingCourse = courseService.findCourseById(id);
            System.out.println("\nCurrent details:");
            existingCourse.display();

            System.out.println("\nEnter new details:");
            System.out.print("Course Name: ");
            String courseName = scanner.nextLine().trim();

            System.out.print("Description: ");
            String description = scanner.nextLine().trim();

            System.out.print("Duration (weeks): ");
            int duration = getIntInput();
            scanner.nextLine();

            courseService.updateCourse(id, courseName, description, duration);

            System.out.println("\n Course updated successfully!");

        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("\n " + e.getMessage());
        }
    }


    private static void handleActivateCourse() {
        try {
            System.out.print("\nEnter Course ID to activate: ");
            int id = getIntInput();
            scanner.nextLine();

            courseService.activateCourse(id);
            System.out.println("\n Course activated successfully!");

        } catch (EntityNotFoundException e) {
            System.out.println("\n " + e.getMessage());
        }
    }


    private static void handleDeactivateCourse() {
        try {
            System.out.print("\nEnter Course ID to deactivate: ");
            int id = getIntInput();
            scanner.nextLine();

            courseService.deactivateCourse(id);
            System.out.println("\n Course deactivated successfully!");

        } catch (EntityNotFoundException e) {
            System.out.println("\n " + e.getMessage());
        }
    }


    private static void handleDeleteCourse() {
        try {
            System.out.print("\nEnter Course ID to delete: ");
            int id = getIntInput();
            scanner.nextLine();

            System.out.print("Are you sure? (yes/no): ");
            String confirm = scanner.nextLine().trim().toLowerCase();

            if (confirm.equals("yes")) {
                courseService.deleteCourse(id);
                System.out.println("\n Course deleted successfully!");
            } else {
                System.out.println("\n Deletion cancelled.");
            }

        } catch (EntityNotFoundException e) {
            System.out.println("\n " + e.getMessage());
        }
    }

    // ========== ENROLLMENT MENU ==========


    private static void handleEnrollmentMenu() {
        boolean inEnrollmentMenu = true;
        while (inEnrollmentMenu) {
            try {
                displayEnrollmentMenu();
                int choice = getIntInput();
                scanner.nextLine();

                inEnrollmentMenu = processEnrollmentMenuChoice(choice);

            } catch (InputMismatchException e) {
                System.out.println("\n Invalid input! Please enter a number.");
                scanner.nextLine();
            } catch (Exception e) {
                System.out.println("\n Error: " + e.getMessage());
            }
        }
    }


    private static void displayEnrollmentMenu() {
        System.out.println("\n" + AppConstants.SEPARATOR);
        System.out.println("ENROLLMENT MANAGEMENT");
        System.out.println(AppConstants.SEPARATOR);
        System.out.println("1. Enroll Student in Course");
        System.out.println("2. View Student's Enrollments");
        System.out.println("3. View Course Enrollments");
        System.out.println("4. View All Enrollments");
        System.out.println("5. Mark Enrollment as Completed");
        System.out.println("6. Cancel Enrollment");
        System.out.println("0. Back to Main Menu");
        System.out.println(AppConstants.SEPARATOR);
        System.out.print("Enter your choice: ");
    }


    private static boolean processEnrollmentMenuChoice(int choice) {
        switch (choice) {
            case MenuOptions.ENROLL_STUDENT:
                handleEnrollStudent();
                return true;
            case MenuOptions.VIEW_STUDENT_ENROLLMENTS:
                handleViewStudentEnrollments();
                return true;
            case MenuOptions.VIEW_COURSE_ENROLLMENTS:
                handleViewCourseEnrollments();
                return true;
            case MenuOptions.VIEW_ALL_ENROLLMENTS:
                handleViewAllEnrollments();
                return true;
            case MenuOptions.MARK_COMPLETED:
                handleMarkCompleted();
                return true;
            case MenuOptions.CANCEL_ENROLLMENT:
                handleCancelEnrollment();
                return true;
            case MenuOptions.BACK_TO_MAIN:
                return false;
            default:
                System.out.println("\n" + AppConstants.INVALID_CHOICE_MESSAGE);
                return true;
        }
    }


    private static void handleEnrollStudent() {
        try {
            System.out.println("\n--- Enroll Student in Course ---");

            System.out.print("Enter Student ID: ");
            int studentId = getIntInput();
            scanner.nextLine();

            System.out.print("Enter Course ID: ");
            int courseId = getIntInput();
            scanner.nextLine();

            Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);

            System.out.println("\n Student enrolled successfully!");
            System.out.println("Enrollment ID: " + enrollment.getId());
            System.out.println("Date: " + enrollment.getEnrollmentDate());

        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("\n " + e.getMessage());
        }
    }


    private static void handleViewStudentEnrollments() {
        try {
            System.out.print("\nEnter Student ID: ");
            int studentId = getIntInput();
            scanner.nextLine();

            List<Enrollment> enrollments = enrollmentService.viewEnrollmentsByStudent(studentId);

            if (enrollments.isEmpty()) {
                System.out.println("\n No enrollments found for this student.");
                return;
            }

            System.out.println("\n--- Student's Enrollments (" + enrollments.size() + ") ---");
            displayEnrollmentList(enrollments);

        } catch (EntityNotFoundException e) {
            System.out.println("\n " + e.getMessage());
        }
    }


    private static void handleViewCourseEnrollments() {
        try {
            System.out.print("\nEnter Course ID: ");
            int courseId = getIntInput();
            scanner.nextLine();

            List<Enrollment> enrollments = enrollmentService.viewEnrollmentsByCourse(courseId);

            if (enrollments.isEmpty()) {
                System.out.println("\n No enrollments found for this course.");
                return;
            }

            System.out.println("\n--- Course Enrollments (" + enrollments.size() + ") ---");
            displayEnrollmentList(enrollments);

        } catch (EntityNotFoundException e) {
            System.out.println("\n " + e.getMessage());
        }
    }

    private static void handleViewAllEnrollments() {
        List<Enrollment> enrollments = enrollmentService.viewAllEnrollments();

        if (enrollments.isEmpty()) {
            System.out.println("\n No enrollments found.");
            return;
        }

        System.out.println("\n--- All Enrollments (" + enrollments.size() + ") ---");
        displayEnrollmentList(enrollments);
    }


    private static void displayEnrollmentList(List<Enrollment> enrollments) {
        System.out.println(AppConstants.DIVIDER);
        System.out.printf("%-5s %-12s %-12s %-15s %-15s%n",
                "ID", "Student ID", "Course ID", "Date", "Status");
        System.out.println(AppConstants.DIVIDER);

        for (Enrollment enrollment : enrollments) {
            System.out.printf("%-5d %-12d %-12d %-15s %-15s%n",
                    enrollment.getId(),
                    enrollment.getStudentId(),
                    enrollment.getCourseId(),
                    enrollment.getEnrollmentDate(),
                    enrollment.getStatus());
        }
        System.out.println(AppConstants.DIVIDER);
    }


    private static void handleMarkCompleted() {
        try {
            System.out.print("\nEnter Enrollment ID to mark as completed: ");
            int id = getIntInput();
            scanner.nextLine();

            enrollmentService.markEnrollmentCompleted(id);
            System.out.println("\n Enrollment marked as completed!");

        } catch (EntityNotFoundException e) {
            System.out.println("\n " + e.getMessage());
        }
    }


    private static void handleCancelEnrollment() {
        try {
            System.out.print("\nEnter Enrollment ID to cancel: ");
            int id = getIntInput();
            scanner.nextLine();

            System.out.print("Are you sure? (yes/no): ");
            String confirm = scanner.nextLine().trim().toLowerCase();

            if (confirm.equals("yes")) {
                enrollmentService.cancelEnrollment(id);
                System.out.println("\n Enrollment cancelled successfully!");
            } else {
                System.out.println("\n Cancellation aborted.");
            }

        } catch (EntityNotFoundException e) {
            System.out.println("\n " + e.getMessage());
        }
    }

    // ========== UTILITY METHODS ==========


    private static int getIntInput() {
        while (true) {
            try {
                return scanner.nextInt();
            } catch (InputMismatchException e) {
                System.out.print("Invalid input! Please enter a number: ");
                scanner.nextLine();  // Clear invalid input
            }
        }
    }
}