package com.nexora.backend.controller;

import com.nexora.backend.model.Job;
import com.nexora.backend.service.JobService;
import com.nexora.backend.dto.JobDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin(origins = "*")
public class JobController {
    
    @Autowired
    private JobService jobService;
    
    @PostMapping
    public ResponseEntity<JobDto> createJob(@RequestBody Job job, @RequestParam Long employerId) {
        JobDto createdJob = jobService.createJob(job, employerId);
        return ResponseEntity.ok(createdJob);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<JobDto> getJobById(@PathVariable Long id) {
        Optional<JobDto> job = jobService.getJobById(id);
        return job.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping
    public ResponseEntity<List<JobDto>> getAllJobs() {
        List<JobDto> jobs = jobService.getAllJobs();
        return ResponseEntity.ok(jobs);
    }
    
    @GetMapping("/active")
    public ResponseEntity<List<JobDto>> getActiveJobs() {
        List<JobDto> jobs = jobService.getActiveJobs();
        return ResponseEntity.ok(jobs);
    }
    
    @GetMapping("/type/{type}")
    public ResponseEntity<List<JobDto>> getJobsByType(@PathVariable String type) {
        try {
            Job.JobType jobType = Job.JobType.valueOf(type.toUpperCase());
            List<JobDto> jobs = jobService.getJobsByType(jobType);
            return ResponseEntity.ok(jobs);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/category/{category}")
    public ResponseEntity<List<JobDto>> getJobsByCategory(@PathVariable String category) {
        try {
            Job.JobCategory jobCategory = Job.JobCategory.valueOf(category.toUpperCase());
            List<JobDto> jobs = jobService.getJobsByCategory(jobCategory);
            return ResponseEntity.ok(jobs);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/internships")
    public ResponseEntity<List<JobDto>> getInternships() {
        List<JobDto> internships = jobService.getInternships();
        return ResponseEntity.ok(internships);
    }
    
    @GetMapping("/remote")
    public ResponseEntity<List<JobDto>> getRemoteJobs() {
        List<JobDto> remoteJobs = jobService.getRemoteJobs();
        return ResponseEntity.ok(remoteJobs);
    }
    
    @GetMapping("/search/location/{location}")
    public ResponseEntity<List<JobDto>> searchJobsByLocation(@PathVariable String location) {
        List<JobDto> jobs = jobService.searchJobsByLocation(location);
        return ResponseEntity.ok(jobs);
    }
    
    @GetMapping("/search/company/{company}")
    public ResponseEntity<List<JobDto>> searchJobsByCompany(@PathVariable String company) {
        List<JobDto> jobs = jobService.searchJobsByCompany(company);
        return ResponseEntity.ok(jobs);
    }
    
    @GetMapping("/search/title/{title}")
    public ResponseEntity<List<JobDto>> searchJobsByTitle(@PathVariable String title) {
        List<JobDto> jobs = jobService.searchJobsByTitle(title);
        return ResponseEntity.ok(jobs);
    }
    
    @GetMapping("/employer/{employerId}")
    public ResponseEntity<List<JobDto>> getJobsByEmployer(@PathVariable Long employerId) {
        List<JobDto> jobs = jobService.getJobsByEmployer(employerId);
        return ResponseEntity.ok(jobs);
    }
    
    @GetMapping("/search/skill/{skill}")
    public ResponseEntity<List<JobDto>> searchJobsBySkill(@PathVariable String skill) {
        List<JobDto> jobs = jobService.searchJobsBySkill(skill);
        return ResponseEntity.ok(jobs);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<JobDto> updateJob(@PathVariable Long id, @RequestBody Job jobDetails) {
        try {
            JobDto updatedJob = jobService.updateJob(id, jobDetails);
            return ResponseEntity.ok(updatedJob);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
        return ResponseEntity.ok().build();
    }
} 