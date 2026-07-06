package com.example.coursemanagentsystem.repositories;

import com.example.coursemanagentsystem.models.Instructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class InstructorRepository {
    private final List<Instructor> instructors = new ArrayList<>();

    public InstructorRepository() {
        instructors.add(new Instructor(1L, "Nguyen Van A", "a@gmail.com", null));
        instructors.add(new Instructor(2L, "Tran Thi B", "b@gmail.com", null));
        instructors.add(new Instructor(3L, "Le Van C", "c@gmail.com", null));
    }

    public List<Instructor> findAll() {
        return instructors;
    }

    public Optional<Instructor> findById(Long id) {
        return instructors.stream()
                .filter(i -> i.getId().equals(id))
                .findFirst();
    }

    public Instructor create(Instructor instructor) {
        Long nextId = instructors.stream().mapToLong(Instructor::getId).max().orElse(0) + 1;
        instructor.setId(nextId);
        instructors.add(instructor);
        return instructor;
    }

    public Instructor update(Long id, Instructor instructor) {
        Instructor existing = findById(id).orElse(null);
        if (existing == null) return null;
        existing.setName(instructor.getName());
        existing.setEmail(instructor.getEmail());
        return existing;
    }

    public Instructor deleteById(Long id) {
        Instructor existing = findById(id).orElse(null);
        if (existing == null) return null;
        instructors.remove(existing);
        return existing;
    }
}
