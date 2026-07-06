package com.example.coursemanagentsystem.repositories;

import com.example.coursemanagentsystem.models.StudentEnrollment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentEnrollmentRepository extends JpaRepository<StudentEnrollment, Long> {
}
