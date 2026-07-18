package com.careerconnect.careerconnectai.entity;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @NotBlank(message = "Student ID is required")
    private String studentId;

    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid email format")
    @NotBlank(message = "Email is required")
    private String email;

    @NotBlank(message = "Programme is required")
    private String programme;

    @Min(value = 2024, message = "Invalid graduation year")
    private int graduationYear;

    @DecimalMin(value = "0.0", message = "CGPA cannot be negative")
    @DecimalMax(value = "10.0", message = "CGPA cannot exceed 10")
    private double cgpa;

    @Min(value = 0, message = "Backlogs cannot be negative")
    private int activeBacklogs;

    @NotEmpty(message = "Skills cannot be empty")
    private List<String> skills;

}