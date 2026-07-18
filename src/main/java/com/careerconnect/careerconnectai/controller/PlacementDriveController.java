package com.careerconnect.careerconnectai.controller;

import com.careerconnect.careerconnectai.entity.PlacementDrive;
import com.careerconnect.careerconnectai.service.PlacementDriveService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/drives")
public class PlacementDriveController {

    private final PlacementDriveService service;

    public PlacementDriveController(PlacementDriveService service) {
        this.service = service;
    }

    @PostMapping
    public PlacementDrive addDrive(@RequestBody PlacementDrive drive) {
        return service.addDrive(drive);
    }

    @GetMapping("/{id}")
    public PlacementDrive getDrive(@PathVariable String id) {
        return service.getDriveById(id);
    }

    @GetMapping
    public Collection<PlacementDrive> getAllDrives() {
        return service.getAllDrives();
    }

    @DeleteMapping("/{id}")
    public String deleteDrive(@PathVariable String id) {
        service.deleteDrive(id);
        return "Placement Drive deleted successfully.";
    }
}