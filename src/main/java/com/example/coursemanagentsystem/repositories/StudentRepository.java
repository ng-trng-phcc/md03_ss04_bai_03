package com.example.coursemanagentsystem.repositories;

import com.example.coursemanagentsystem.models.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
