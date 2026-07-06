package com.example.coursemanagentsystem.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class InstructorCreateRequest {
    private String name;
    private String email;
}
