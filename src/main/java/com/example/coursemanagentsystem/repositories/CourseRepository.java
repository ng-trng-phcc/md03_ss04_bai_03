package com.example.coursemanagentsystem.repositories;

import com.example.coursemanagentsystem.models.Course;
import com.example.coursemanagentsystem.models.CourseStatus;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepository {
    private final List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        courses.add(new Course(1L, "Java Spring Boot", CourseStatus.ACTIVE, 1L));
        courses.add(new Course(2L, "React Fundamentals", CourseStatus.ACTIVE, 2L));
        courses.add(new Course(3L, "Database Design", CourseStatus.INACTIVE, 3L));
    }

    public List<Course> findAll() {
        return courses;
    }

    public Optional<Course> findById(Long id) {
        return courses.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst();
    }

    public Course create(Course course) {
        Long nextId = courses.stream().mapToLong(Course::getId).max().orElse(0) + 1;
        course.setId(nextId);
        courses.add(course);
        return course;
    }

    public Course update(Long id, Course course) {
        Course existing = findById(id).orElse(null);
        if (existing == null) return null;
        existing.setTitle(course.getTitle());
        existing.setStatus(course.getStatus());
        existing.setInstructorId(course.getInstructorId());
        return existing;
    }

    public Course deleteById(Long id) {
        Course existing = findById(id).orElse(null);
        if (existing == null) return null;
        courses.remove(existing);
        return existing;
    }
}
