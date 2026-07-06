package com.example.coursemanagentsystem.services;

import com.example.coursemanagentsystem.models.Course;
import com.example.coursemanagentsystem.repositories.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    @Autowired
    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }

    public Course createCourse(Course course) {
        return courseRepository.create(course);
    }

    public Course updateCourse(Long id, Course course) {
        Course result = courseRepository.update(id, course);
        if (result == null) throw new RuntimeException("Course not found");
        return result;
    }

    public Course deleteCourseById(Long id) {
        Course result = courseRepository.deleteById(id);
        if (result == null) throw new RuntimeException("Course not found");
        return result;
    }
}
