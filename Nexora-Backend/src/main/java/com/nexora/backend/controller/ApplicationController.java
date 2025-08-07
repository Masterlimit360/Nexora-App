package com.nexora.backend.controller;

import com.nexora.backend.model.Application;
import com.nexora.backend.service.ApplicationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/applications")
@CrossOrigin(origins = "*")
public class ApplicationController {
    
    @Autowired
    private ApplicationService applicationService;
    
    @PostMapping
    public ResponseEntity<Application> createApplication(@RequestBody Application application, 
                                                      @RequestParam Long jobId, 
                                                      @RequestParam Long applicantId) {
        try {
            Application createdApplication = applicationService.createApplication(application, jobId, applicantId);
            return ResponseEntity.ok(createdApplication);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Application> getApplicationById(@PathVariable Long id) {
        Optional<Application> application = applicationService.getApplicationById(id);
        return application.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/applicant/{applicantId}")
    public ResponseEntity<List<Application>> getApplicationsByApplicant(@PathVariable Long applicantId) {
        List<Application> applications = applicationService.getApplicationsByApplicant(applicantId);
        return ResponseEntity.ok(applications);
    }
    
    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<Application>> getApplicationsByJob(@PathVariable Long jobId) {
        List<Application> applications = applicationService.getApplicationsByJob(jobId);
        return ResponseEntity.ok(applications);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Application>> getApplicationsByStatus(@PathVariable String status) {
        try {
            Application.ApplicationStatus applicationStatus = Application.ApplicationStatus.valueOf(status.toUpperCase());
            List<Application> applications = applicationService.getApplicationsByStatus(applicationStatus);
            return ResponseEntity.ok(applications);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/applicant/{applicantId}/status/{status}")
    public ResponseEntity<List<Application>> getApplicationsByApplicantAndStatus(@PathVariable Long applicantId, 
                                                                              @PathVariable String status) {
        try {
            Application.ApplicationStatus applicationStatus = Application.ApplicationStatus.valueOf(status.toUpperCase());
            List<Application> applications = applicationService.getApplicationsByApplicantAndStatus(applicantId, applicationStatus);
            return ResponseEntity.ok(applications);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/job/{jobId}/status/{status}")
    public ResponseEntity<List<Application>> getApplicationsByJobAndStatus(@PathVariable Long jobId, 
                                                                        @PathVariable String status) {
        try {
            Application.ApplicationStatus applicationStatus = Application.ApplicationStatus.valueOf(status.toUpperCase());
            List<Application> applications = applicationService.getApplicationsByJobAndStatus(jobId, applicationStatus);
            return ResponseEntity.ok(applications);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}/status")
    public ResponseEntity<Application> updateApplicationStatus(@PathVariable Long id, 
                                                           @RequestParam String status) {
        try {
            Application.ApplicationStatus applicationStatus = Application.ApplicationStatus.valueOf(status.toUpperCase());
            Application updatedApplication = applicationService.updateApplicationStatus(id, applicationStatus);
            return ResponseEntity.ok(updatedApplication);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteApplication(@PathVariable Long id) {
        applicationService.deleteApplication(id);
        return ResponseEntity.ok().build();
    }
    
    @GetMapping("/check")
    public ResponseEntity<Boolean> hasApplied(@RequestParam Long jobId, @RequestParam Long applicantId) {
        boolean hasApplied = applicationService.hasApplied(jobId, applicantId);
        return ResponseEntity.ok(hasApplied);
    }
} 