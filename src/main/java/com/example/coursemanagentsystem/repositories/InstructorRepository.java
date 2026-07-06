package com.example.coursemanagentsystem.repositories;

import com.example.coursemanagentsystem.models.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InstructorRepository extends JpaRepository<Instructor, Long> {
}
