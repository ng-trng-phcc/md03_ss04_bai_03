package com.example.coursemanagentsystem.repositories;

import com.example.coursemanagentsystem.models.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
