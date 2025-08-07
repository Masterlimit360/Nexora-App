package com.nexora.backend.service;

import com.nexora.backend.model.Job;
import com.nexora.backend.model.User;
import com.nexora.backend.repository.JobRepository;
import com.nexora.backend.repository.UserRepository;
import com.nexora.backend.dto.JobDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class JobService {
    
    @Autowired
    private JobRepository jobRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public JobDto createJob(Job job, Long employerId) {
        User employer = userRepository.findById(employerId)
                .orElseThrow(() -> new RuntimeException("Employer not found"));
        job.setEmployer(employer);
        Job savedJob = jobRepository.save(job);
        return JobDto.fromJob(savedJob);
    }
    
    public Optional<JobDto> getJobById(Long id) {
        return jobRepository.findById(id)
                .map(JobDto::fromJob);
    }
    
    public List<JobDto> getAllJobs() {
        return jobRepository.findAll().stream()
                .map(JobDto::fromJob)
                .collect(Collectors.toList());
    }
    
    public List<JobDto> getActiveJobs() {
        return jobRepository.findByStatus(Job.JobStatus.ACTIVE).stream()
                .map(JobDto::fromJob)
                .collect(Collectors.toList());
    }
    
    public List<JobDto> getJobsByType(Job.JobType type) {
        return jobRepository.findByType(type).stream()
                .map(JobDto::fromJob)
                .collect(Collectors.toList());
    }
    
    public List<JobDto> getJobsByCategory(Job.JobCategory category) {
        return jobRepository.findByCategory(category).stream()
                .map(JobDto::fromJob)
                .collect(Collectors.toList());
    }
    
    public List<JobDto> getInternships() {
        return jobRepository.findByIsInternshipTrue().stream()
                .map(JobDto::fromJob)
                .collect(Collectors.toList());
    }
    
    public List<JobDto> getRemoteJobs() {
        return jobRepository.findByIsRemoteTrue().stream()
                .map(JobDto::fromJob)
                .collect(Collectors.toList());
    }
    
    public List<JobDto> searchJobsByLocation(String location) {
        return jobRepository.findByLocationContainingIgnoreCase(location).stream()
                .map(JobDto::fromJob)
                .collect(Collectors.toList());
    }
    
    public List<JobDto> searchJobsByCompany(String company) {
        return jobRepository.findByCompanyContainingIgnoreCase(company).stream()
                .map(JobDto::fromJob)
                .collect(Collectors.toList());
    }
    
    public List<JobDto> searchJobsByTitle(String title) {
        return jobRepository.findByTitleContainingIgnoreCase(title).stream()
                .map(JobDto::fromJob)
                .collect(Collectors.toList());
    }
    
    public List<JobDto> getJobsByEmployer(Long employerId) {
        return jobRepository.findByEmployerId(employerId).stream()
                .map(JobDto::fromJob)
                .collect(Collectors.toList());
    }
    
    public List<JobDto> searchJobsBySkill(String skill) {
        return jobRepository.findBySkillsContainingIgnoreCase(skill).stream()
                .map(JobDto::fromJob)
                .collect(Collectors.toList());
    }
    
    public JobDto updateJob(Long id, Job jobDetails) {
        Job job = jobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        
        job.setTitle(jobDetails.getTitle());
        job.setDescription(jobDetails.getDescription());
        job.setCompany(jobDetails.getCompany());
        job.setLocation(jobDetails.getLocation());
        job.setType(jobDetails.getType());
        job.setCategory(jobDetails.getCategory());
        job.setRequirements(jobDetails.getRequirements());
        job.setResponsibilities(jobDetails.getResponsibilities());
        job.setBenefits(jobDetails.getBenefits());
        job.setSalaryMin(jobDetails.getSalaryMin());
        job.setSalaryMax(jobDetails.getSalaryMax());
        job.setExperienceLevel(jobDetails.getExperienceLevel());
        job.setSkills(jobDetails.getSkills());
        job.setIsRemote(jobDetails.getIsRemote());
        job.setIsInternship(jobDetails.getIsInternship());
        job.setStatus(jobDetails.getStatus());
        job.setApplicationDeadline(jobDetails.getApplicationDeadline());
        
        Job updatedJob = jobRepository.save(job);
        return JobDto.fromJob(updatedJob);
    }
    
    public void deleteJob(Long id) {
        jobRepository.deleteById(id);
    }
} 