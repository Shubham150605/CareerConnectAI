package com.careerconnect.careerconnectai.service;

import com.careerconnect.careerconnectai.entity.PlacementDrive;
import com.careerconnect.careerconnectai.repository.PlacementDriveRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class PlacementDriveService {

    private final PlacementDriveRepository repository;

    public PlacementDriveService(PlacementDriveRepository repository) {
        this.repository = repository;
    }

    public PlacementDrive addDrive(PlacementDrive drive) {
        return repository.save(drive);
    }

    public PlacementDrive getDriveById(String driveId) {
        return repository.findById(driveId);
    }

    public Collection<PlacementDrive> getAllDrives() {
        return repository.findAll();
    }

    public void deleteDrive(String driveId) {
        repository.deleteById(driveId);
    }
}