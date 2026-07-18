package com.careerconnect.careerconnectai.strategy;

import com.careerconnect.careerconnectai.dto.EligibilityResult;
import com.careerconnect.careerconnectai.entity.PlacementDrive;
import com.careerconnect.careerconnectai.entity.Student;

public interface EligibilityStrategy {

    EligibilityResult evaluate(Student student, PlacementDrive drive);
}