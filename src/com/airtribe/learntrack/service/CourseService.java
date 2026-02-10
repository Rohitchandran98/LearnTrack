package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;
import java.util.List;


public class CourseService {

    private CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course addCourse(String courseName, String description, int durationInWeeks)
            throws InvalidInputException {

        // Validate inputs
        if (!InputValidator.isNotEmpty(courseName)) {
            throw new InvalidInputException("Course name cannot be empty");
        }
        if (!InputValidator.isPositiveNumber(durationInWeeks)) {
            throw new InvalidInputException("Duration must be a positive number");
        }

        // Generate ID
        int id = IdGenerator.getNextCourseId();

        // Create course
        Course course = new Course(id, courseName, description, durationInWeeks, true);

        // Save to repository
        courseRepository.save(course);

        return course;
    }


    public List<Course> viewAllCourses() {
        return courseRepository.findAll();
    }


    public Course findCourseById(int id) throws EntityNotFoundException {
        return courseRepository.findById(id);
    }

    public void activateCourse(int id) throws EntityNotFoundException {
        Course course = courseRepository.findById(id);
        course.setActive(true);
        courseRepository.update(course);
    }


    public void deactivateCourse(int id) throws EntityNotFoundException {
        Course course = courseRepository.findById(id);
        course.setActive(false);
        courseRepository.update(course);
    }


    public void updateCourse(int id, String courseName, String description, int durationInWeeks)
            throws EntityNotFoundException, InvalidInputException {

        if (!InputValidator.isNotEmpty(courseName)) {
            throw new InvalidInputException("Course name cannot be empty");
        }
        if (!InputValidator.isPositiveNumber(durationInWeeks)) {
            throw new InvalidInputException("Duration must be a positive number");
        }

        Course course = courseRepository.findById(id);
        course.setCourseName(courseName);
        course.setDescription(description);
        course.setDurationInWeeks(durationInWeeks);

        courseRepository.update(course);
    }


    public void deleteCourse(int id) throws EntityNotFoundException {
        courseRepository.delete(id);
    }


    public int getTotalCourses() {
        return courseRepository.count();
    }
}