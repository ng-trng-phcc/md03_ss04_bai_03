package com.example.coursemanagentsystem.repositories;

import com.example.coursemanagentsystem.models.StudentEnrollment;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class StudentEnrollmentRepository {
    private final List<StudentEnrollment> enrollments = new ArrayList<>();

    public List<StudentEnrollment> findAll() {
        return enrollments;
    }

    public Optional<StudentEnrollment> findById(Long id) {
        return enrollments.stream()
                .filter(e -> e.getId().equals(id))
                .findFirst();
    }

    public StudentEnrollment create(StudentEnrollment enrollment) {
        Long nextId = enrollments.stream().mapToLong(StudentEnrollment::getId).max().orElse(0) + 1;
        enrollment.setId(nextId);
        enrollments.add(enrollment);
        return enrollment;
    }

    public StudentEnrollment update(Long id, StudentEnrollment enrollment) {
        StudentEnrollment existing = findById(id).orElse(null);
        if (existing == null) return null;
        existing.setStudent(enrollment.getStudent());
        existing.setCourse(enrollment.getCourse());
        return existing;
    }

    public StudentEnrollment deleteById(Long id) {
        StudentEnrollment existing = findById(id).orElse(null);
        if (existing == null) return null;
        enrollments.remove(existing);
        return existing;
    }
}
