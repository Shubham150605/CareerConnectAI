package com.careerconnect.careerconnectai.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Application {

    private String applicationId;
    private String studentId;
    private String driveId;
    private ApplicationStatus status;

}
