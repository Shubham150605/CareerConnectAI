package com.careerconnect.careerconnectai.repository;

import com.careerconnect.careerconnectai.entity.PlacementDrive;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Repository
public class PlacementDriveRepository {

    private final Map<String, PlacementDrive> drives = new HashMap<>();

    public PlacementDrive save(PlacementDrive drive) {
        drives.put(drive.getDriveId(), drive);
        return drive;
    }

    public PlacementDrive findById(String driveId) {
        return drives.get(driveId);
    }

    public Collection<PlacementDrive> findAll() {
        return drives.values();
    }

    public void deleteById(String driveId) {
        drives.remove(driveId);
    }
}