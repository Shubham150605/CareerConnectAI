package com.careerconnect.careerconnectai.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

import jakarta.validation.constraints.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlacementDrive {

    @NotBlank(message = "Drive ID is required")
    private String driveId;

    @NotBlank(message = "Company ID is required")
    private String companyId;

    @NotBlank(message = "Job role is required")
    private String jobRole;

    @DecimalMin(value = "0.0")
    @DecimalMax(value = "10.0")
    private double minimumCgpa;

    @Min(0)
    private int allowedBacklogs;

    @NotEmpty(message = "Required skills cannot be empty")
    private List<String> requiredSkills;

}
