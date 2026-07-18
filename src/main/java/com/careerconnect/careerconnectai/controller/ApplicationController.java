package com.careerconnect.careerconnectai.controller;

import com.careerconnect.careerconnectai.dto.ApplicationResponseDTO;
import com.careerconnect.careerconnectai.service.ApplicationService;
import org.springframework.web.bind.annotation.*;
import com.careerconnect.careerconnectai.entity.ApplicationStatus;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    private final ApplicationService service;

    public ApplicationController(ApplicationService service) {
        this.service = service;
    }

    @PostMapping("/apply")
    public ApplicationResponseDTO apply(@RequestParam String studentId,
                                        @RequestParam String driveId) {

        return service.apply(studentId, driveId);
    }
    @PatchMapping("/{applicationId}/status")
    public ApplicationResponseDTO updateStatus(
            @PathVariable String applicationId,
            @RequestParam ApplicationStatus status) {

        return service.updateStatus(applicationId, status);
    }
}