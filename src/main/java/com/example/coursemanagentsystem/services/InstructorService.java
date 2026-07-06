package com.example.coursemanagentsystem.services;

import com.example.coursemanagentsystem.models.Instructor;
import com.example.coursemanagentsystem.repositories.InstructorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InstructorService {

    private final InstructorRepository instructorRepository;

    @Autowired
    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    public List<Instructor> getAllInstructors() {
        return instructorRepository.findAll();
    }

    public Instructor getInstructorById(Long id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor not found"));
    }

    public Instructor createInstructor(Instructor instructor) {
        return instructorRepository.create(instructor);
    }

    public Instructor updateInstructor(Long id, Instructor instructor) {
        Instructor result = instructorRepository.update(id, instructor);
        if (result == null) throw new RuntimeException("Instructor not found");
        return result;
    }

    public Instructor deleteInstructorById(Long id) {
        Instructor result = instructorRepository.deleteById(id);
        if (result == null) throw new RuntimeException("Instructor not found");
        return result;
    }
}
