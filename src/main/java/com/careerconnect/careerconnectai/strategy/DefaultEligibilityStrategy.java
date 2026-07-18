package com.careerconnect.careerconnectai.strategy;

import com.careerconnect.careerconnectai.dto.EligibilityResult;
import com.careerconnect.careerconnectai.entity.PlacementDrive;
import com.careerconnect.careerconnectai.entity.Student;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DefaultEligibilityStrategy implements EligibilityStrategy {

    @Override
    public EligibilityResult evaluate(Student student, PlacementDrive drive) {

        List<String> reasons = new ArrayList<>();

        if (student.getCgpa() < drive.getMinimumCgpa()) {
            reasons.add("Minimum CGPA required: " + drive.getMinimumCgpa());
        }

        if (student.getActiveBacklogs() > drive.getAllowedBacklogs()) {
            reasons.add("Too many active backlogs.");
        }

        for (String skill : drive.getRequiredSkills()) {
            if (!student.getSkills().contains(skill)) {
                reasons.add("Missing required skill: " + skill);
            }
        }

        boolean eligible = reasons.isEmpty();

        if (eligible) {
            reasons.add("Student satisfies all eligibility criteria.");
        }

        return new EligibilityResult(eligible, reasons);
    }
}