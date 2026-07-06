package com.example.coursemanagentsystem.repositories;

import com.example.coursemanagentsystem.models.Course;
import com.example.coursemanagentsystem.models.CourseStatus;
import com.example.coursemanagentsystem.models.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class CourseRepository {
    private final List<Course> courses = new ArrayList<>();

    public CourseRepository() {
        Instructor instructor1 = new Instructor(1L, "Nguyen Van A", "a@gmail.com", null);
        Instructor instructor2 = new Instructor(2L, "Tran Thi B", "b@gmail.com", null);
        Instructor instructor3 = new Instructor(3L, "Le Van C", "c@gmail.com", null);

        courses.add(new Course(1L, "Java Spring Boot", CourseStatus.ACTIVE, instructor1, null));
        courses.add(new Course(2L, "React Fundamentals", CourseStatus.ACTIVE, instructor2, null));
        courses.add(new Course(3L, "Database Design", CourseStatus.INACTIVE, instructor3, null));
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
        existing.setInstructor(course.getInstructor());
        return existing;
    }

    public Course deleteById(Long id) {
        Course existing = findById(id).orElse(null);
        if (existing == null) return null;
        courses.remove(existing);
        return existing;
    }
}
