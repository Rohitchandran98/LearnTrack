package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import java.time.LocalDate;
import java.util.List;


public class EnrollmentService {

    private EnrollmentRepository enrollmentRepository;
    private StudentRepository studentRepository;
    private CourseRepository courseRepository;

    public EnrollmentService(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.enrollmentRepository = new EnrollmentRepository();
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }


    public Enrollment enrollStudent(int studentId, int courseId)
            throws EntityNotFoundException, InvalidInputException {

        // Check student exists
        Student student = studentRepository.findById(studentId);
        if (!student.isActive()) {
            throw new InvalidInputException("Cannot enroll inactive student");
        }

        // Check course exists
        Course course = courseRepository.findById(courseId);
        if (!course.isActive()) {
            throw new InvalidInputException("Cannot enroll in inactive course");
        }

        // Check if already enrolled
        List<Enrollment> existingEnrollments = enrollmentRepository.findByStudentId(studentId);
        for (Enrollment enrollment : existingEnrollments) {
            if (enrollment.getCourseId() == courseId &&
                    enrollment.getStatus() == EnrollmentStatus.ACTIVE) {
                throw new InvalidInputException("Student is already enrolled in this course");
            }
        }

        // Create enrollment
        int id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId,
                LocalDate.now(), EnrollmentStatus.ACTIVE);

        // Save to repository
        enrollmentRepository.save(enrollment);

        return enrollment;
    }


    public List<Enrollment> viewEnrollmentsByStudent(int studentId) throws EntityNotFoundException {
        // Verify student exists
        studentRepository.findById(studentId);

        return enrollmentRepository.findByStudentId(studentId);
    }


    public List<Enrollment> viewEnrollmentsByCourse(int courseId) throws EntityNotFoundException {
        // Verify course exists
        courseRepository.findById(courseId);

        return enrollmentRepository.findByCourseId(courseId);
    }


    public void markEnrollmentCompleted(int enrollmentId) throws EntityNotFoundException {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId);
        enrollment.setStatus(EnrollmentStatus.COMPLETED);
        enrollmentRepository.update(enrollment);
    }


    public void cancelEnrollment(int enrollmentId) throws EntityNotFoundException {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId);
        enrollment.setStatus(EnrollmentStatus.CANCELLED);
        enrollmentRepository.update(enrollment);
    }


    public List<Enrollment> viewAllEnrollments() {
        return enrollmentRepository.findAll();
    }


    public int getTotalEnrollments() {
        return enrollmentRepository.count();
    }
}