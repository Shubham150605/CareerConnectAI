package com.careerconnect.careerconnectai.dto;

import com.careerconnect.careerconnectai.entity.ApplicationStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApplicationResponseDTO {

    private String applicationId;
    private String studentId;
    private String driveId;
    private ApplicationStatus status;
    private String message;
}