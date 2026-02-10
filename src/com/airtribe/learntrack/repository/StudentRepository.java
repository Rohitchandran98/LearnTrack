package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import java.util.ArrayList;
import java.util.List;

public class StudentRepository {

    private List<Student> students;

    public StudentRepository() {
        this.students = new ArrayList<>();
    }

    public void save(Student student){
        students.add(student);
    }

    public Student findById(int id) throws EntityNotFoundException {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        throw new EntityNotFoundException("Student with id " + id + " not found.");
    }

    public List<Student> findAll() {
        return new ArrayList<>(students);  // Return copy to prevent external modification
    }


    public void delete(int id) throws EntityNotFoundException {
        Student student = findById(id);  // Will throw exception if not found
        students.remove(student);
    }


    public void update(Student updatedStudent) throws EntityNotFoundException {
        Student existingStudent = findById(updatedStudent.getId());

        // Update fields
        existingStudent.setFirstName(updatedStudent.getFirstName());
        existingStudent.setLastName(updatedStudent.getLastName());
        existingStudent.setEmail(updatedStudent.getEmail());
        existingStudent.setBatch(updatedStudent.getBatch());
        existingStudent.setActive(updatedStudent.isActive());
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
        return students.size();
    }
}