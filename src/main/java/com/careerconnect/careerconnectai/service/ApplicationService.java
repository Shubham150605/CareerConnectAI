package com.careerconnect.careerconnectai.service;

import com.careerconnect.careerconnectai.dto.ApplicationResponseDTO;
import com.careerconnect.careerconnectai.dto.EligibilityResult;
import com.careerconnect.careerconnectai.entity.Application;
import com.careerconnect.careerconnectai.entity.ApplicationStatus;
import com.careerconnect.careerconnectai.entity.PlacementDrive;
import com.careerconnect.careerconnectai.entity.Student;
import com.careerconnect.careerconnectai.repository.ApplicationRepository;
import com.careerconnect.careerconnectai.repository.PlacementDriveRepository;
import com.careerconnect.careerconnectai.repository.StudentRepository;
import com.careerconnect.careerconnectai.strategy.EligibilityStrategy;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final StudentRepository studentRepository;
    private final PlacementDriveRepository driveRepository;
    private final EligibilityStrategy eligibilityStrategy;

    public ApplicationService(ApplicationRepository applicationRepository,
                              StudentRepository studentRepository,
                              PlacementDriveRepository driveRepository,
                              EligibilityStrategy eligibilityStrategy) {

        this.applicationRepository = applicationRepository;
        this.studentRepository = studentRepository;
        this.driveRepository = driveRepository;
        this.eligibilityStrategy = eligibilityStrategy;
    }

    public ApplicationResponseDTO apply(String studentId, String driveId) {

        Student student = studentRepository.findById(studentId);
        PlacementDrive drive = driveRepository.findById(driveId);

        if (student == null || drive == null) {
            return new ApplicationResponseDTO(
                    null,
                    studentId,
                    driveId,
                    null,
                    "Student or Drive not found."
            );
        }

        EligibilityResult result = eligibilityStrategy.evaluate(student, drive);

        if (!result.isEligible()) {
            return new ApplicationResponseDTO(
                    null,
                    studentId,
                    driveId,
                    null,
                    result.getReasons().toString()
            );
        }

        Application existing =
                applicationRepository.findByStudentIdAndDriveId(studentId, driveId);

        if (existing != null) {
            return new ApplicationResponseDTO(
                    existing.getApplicationId(),
                    studentId,
                    driveId,
                    existing.getStatus(),
                    "Student has already applied for this drive."
            );
        }

        Application application = new Application(
                UUID.randomUUID().toString(),
                studentId,
                driveId,
                ApplicationStatus.APPLIED
        );

        applicationRepository.save(application);

        return new ApplicationResponseDTO(
                application.getApplicationId(),
                studentId,
                driveId,
                application.getStatus(),
                "Application submitted successfully."
        );
    }
    public ApplicationResponseDTO updateStatus(String applicationId,
                                               ApplicationStatus newStatus) {

        Application application = applicationRepository.findById(applicationId);

        if (application == null) {
            return new ApplicationResponseDTO(
                    null,
                    null,
                    null,
                    null,
                    "Application not found."
            );
        }

        ApplicationStatus current = application.getStatus();

        boolean validTransition = false;

        switch (current) {

            case APPLIED:
                validTransition = (newStatus == ApplicationStatus.UNDER_REVIEW
                        || newStatus == ApplicationStatus.REJECTED);
                break;

            case UNDER_REVIEW:
                validTransition = (newStatus == ApplicationStatus.SHORTLISTED
                        || newStatus == ApplicationStatus.REJECTED);
                break;

            case SHORTLISTED:
                validTransition = (newStatus == ApplicationStatus.SELECTED
                        || newStatus == ApplicationStatus.REJECTED);
                break;

            default:
                validTransition = false;
        }

        if (!validTransition) {

            return new ApplicationResponseDTO(
                    application.getApplicationId(),
                    application.getStudentId(),
                    application.getDriveId(),
                    application.getStatus(),
                    "Invalid status transition."
            );
        }

        application.setStatus(newStatus);

        applicationRepository.save(application);

        return new ApplicationResponseDTO(
                application.getApplicationId(),
                application.getStudentId(),
                application.getDriveId(),
                application.getStatus(),
                "Status updated successfully."
        );
    }
}
