package com.careerconnect.careerconnectai.repository;

import com.careerconnect.careerconnectai.entity.Application;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Repository
public class ApplicationRepository {

    private final Map<String, Application> applications = new HashMap<>();

    public Application save(Application application) {
        applications.put(application.getApplicationId(), application);
        return application;
    }

    public Application findById(String applicationId) {
        return applications.get(applicationId);
    }

    public Collection<Application> findAll() {
        return applications.values();
    }

    public Application findByStudentIdAndDriveId(String studentId, String driveId) {

        for (Application application : applications.values()) {

            if (application.getStudentId().equals(studentId)
                    && application.getDriveId().equals(driveId)) {

                return application;
            }
        }

        return null;
    }

    public void deleteById(String applicationId) {
        applications.remove(applicationId);
    }
}