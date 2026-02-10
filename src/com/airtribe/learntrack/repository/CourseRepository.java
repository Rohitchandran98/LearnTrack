package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import java.util.ArrayList;
import java.util.List;


public class CourseRepository {

    private List<Course> courses;

    public CourseRepository() {
        this.courses = new ArrayList<>();
    }

    public void save(Course course) {
        courses.add(course);
    }

    public Course findById(int id) throws EntityNotFoundException {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        throw new EntityNotFoundException("Course with ID " + id + " not found");
    }

    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    public void delete(int id) throws EntityNotFoundException {
        Course course = findById(id);
        courses.remove(course);
    }

    public void update(Course updatedCourse) throws EntityNotFoundException {
        Course existingCourse = findById(updatedCourse.getId());

        existingCourse.setCourseName(updatedCourse.getCourseName());
        existingCourse.setDescription(updatedCourse.getDescription());
        existingCourse.setDurationInWeeks(updatedCourse.getDurationInWeeks());
        existingCourse.setActive(updatedCourse.isActive());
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
        return courses.size();
    }
}