package com.example.coursemanagentsystem.services;

import com.example.coursemanagentsystem.models.StudentEnrollment;
import com.example.coursemanagentsystem.repositories.StudentEnrollmentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentEnrollmentService {

    private final StudentEnrollmentRepository enrollmentRepository;

    public List<StudentEnrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    public StudentEnrollment getEnrollmentById(Long id) {
        return enrollmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
    }

    public StudentEnrollment createEnrollment(StudentEnrollment enrollment) {
        return enrollmentRepository.create(enrollment);
    }

    public StudentEnrollment updateEnrollment(Long id, StudentEnrollment enrollment) {
        StudentEnrollment result = enrollmentRepository.update(id, enrollment);
        if (result == null) throw new RuntimeException("Enrollment not found");
        return result;
    }

    public StudentEnrollment deleteEnrollmentById(Long id) {
        StudentEnrollment result = enrollmentRepository.deleteById(id);
        if (result == null) throw new RuntimeException("Enrollment not found");
        return result;
    }
}
