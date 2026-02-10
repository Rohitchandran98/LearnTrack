package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;
import java.util.List;


public class StudentService {

    private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }


    public Student addStudent(String firstName, String lastName, String email, String batch)
            throws InvalidInputException {

        // Validate inputs
        if (!InputValidator.isNotEmpty(firstName)) {
            throw new InvalidInputException("First name cannot be empty");
        }
        if (!InputValidator.isNotEmpty(lastName)) {
            throw new InvalidInputException("Last name cannot be empty");
        }
        if (!InputValidator.isValidEmail(email)) {
            throw new InvalidInputException("Invalid email format");
        }
        if (!InputValidator.isNotEmpty(batch)) {
            throw new InvalidInputException("Batch cannot be empty");
        }

        // Generate ID
        int id = IdGenerator.getNextStudentId();

        // Create student
        Student student = new Student(id, firstName, lastName, email, batch, true);

        // Save to repository
        studentRepository.save(student);

        return student;
    }


    public List<Student> viewAllStudents() {
        return studentRepository.findAll();
    }

    public Student findStudentById(int id) throws EntityNotFoundException {
        return studentRepository.findById(id);
    }


    public void deactivateStudent(int id) throws EntityNotFoundException {
        Student student = studentRepository.findById(id);
        student.setActive(false);
        studentRepository.update(student);
    }


    public void activateStudent(int id) throws EntityNotFoundException {
        Student student = studentRepository.findById(id);
        student.setActive(true);
        studentRepository.update(student);
    }



    public void updateStudent(int id, String firstName, String lastName, String email, String batch)
            throws EntityNotFoundException, InvalidInputException {

        // Validate inputs
        if (!InputValidator.isNotEmpty(firstName)) {
            throw new InvalidInputException("First name cannot be empty");
        }
        if (!InputValidator.isNotEmpty(lastName)) {
            throw new InvalidInputException("Last name cannot be empty");
        }
        if (!InputValidator.isValidEmail(email)) {
            throw new InvalidInputException("Invalid email format");
        }

        // Get existing student
        Student student = studentRepository.findById(id);

        // Update fields
        student.setFirstName(firstName);
        student.setLastName(lastName);
        student.setEmail(email);
        student.setBatch(batch);

        // Save changes
        studentRepository.update(student);
    }


    public void deleteStudent(int id) throws EntityNotFoundException {
        studentRepository.delete(id);
    }


    public int getTotalStudents() {
        return studentRepository.count();
    }


    public int getActiveStudentsCount() {
        List<Student> allStudents = studentRepository.findAll();
        int count = 0;
        for (Student student : allStudents) {
            if (student.isActive()) {
                count++;
            }
        }
        return count;
    }
}