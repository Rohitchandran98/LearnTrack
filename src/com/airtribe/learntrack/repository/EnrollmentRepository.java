package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import java.util.ArrayList;
import java.util.List;


public class EnrollmentRepository {

    private List<Enrollment> enrollments;

    public EnrollmentRepository() {
        this.enrollments = new ArrayList<>();
    }

    public void save(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    public Enrollment findById(int id) throws EntityNotFoundException {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == id) {
                return enrollment;
            }
        }
        throw new EntityNotFoundException("Enrollment with ID " + id + " not found");
    }

    public List<Enrollment> findAll() {
        return new ArrayList<>(enrollments);
    }


    public List<Enrollment> findByStudentId(int studentId) {
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                result.add(enrollment);
            }
        }
        return result;
    }


    public List<Enrollment> findByCourseId(int courseId) {
        List<Enrollment> result = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getCourseId() == courseId) {
                result.add(enrollment);
            }
        }
        return result;
    }

    public void delete(int id) throws EntityNotFoundException {
        Enrollment enrollment = findById(id);
        enrollments.remove(enrollment);
    }

    public void update(Enrollment updatedEnrollment) throws EntityNotFoundException {
        Enrollment existingEnrollment = findById(updatedEnrollment.getId());

        existingEnrollment.setStudentId(updatedEnrollment.getStudentId());
        existingEnrollment.setCourseId(updatedEnrollment.getCourseId());
        existingEnrollment.setEnrollmentDate(updatedEnrollment.getEnrollmentDate());
        existingEnrollment.setStatus(updatedEnrollment.getStatus());
    }

    public boolean exists(int id) {
        try {
            findById(id);
            return true;
        } catch (EntityNotFoundException e) {
            return false;
        }
    }

    public int count() {
        return enrollments.size();
    }
}