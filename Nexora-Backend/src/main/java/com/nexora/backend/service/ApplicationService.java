package com.nexora.backend.service;

import com.nexora.backend.model.Application;
import com.nexora.backend.model.Job;
import com.nexora.backend.model.User;
import com.nexora.backend.repository.ApplicationRepository;
import com.nexora.backend.repository.JobRepository;
import com.nexora.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class ApplicationService {
    
    @Autowired
    private ApplicationRepository applicationRepository;
    
    @Autowired
    private JobRepository jobRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public Application createApplication(Application application, Long jobId, Long applicantId) {
        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new RuntimeException("Job not found"));
        User applicant = userRepository.findById(applicantId)
                .orElseThrow(() -> new RuntimeException("Applicant not found"));
        
        if (applicationRepository.existsByJobIdAndApplicantId(jobId, applicantId)) {
            throw new RuntimeException("Application already exists");
        }
        
        application.setJob(job);
        application.setApplicant(applicant);
        return applicationRepository.save(application);
    }
    
    public Optional<Application> getApplicationById(Long id) {
        return applicationRepository.findById(id);
    }
    
    public List<Application> getApplicationsByApplicant(Long applicantId) {
        return applicationRepository.findByApplicantId(applicantId);
    }
    
    public List<Application> getApplicationsByJob(Long jobId) {
        return applicationRepository.findByJobId(jobId);
    }
    
    public List<Application> getApplicationsByStatus(Application.ApplicationStatus status) {
        return applicationRepository.findByStatus(status);
    }
    
    public List<Application> getApplicationsByApplicantAndStatus(Long applicantId, Application.ApplicationStatus status) {
        return applicationRepository.findByApplicantIdAndStatus(applicantId, status);
    }
    
    public List<Application> getApplicationsByJobAndStatus(Long jobId, Application.ApplicationStatus status) {
        return applicationRepository.findByJobIdAndStatus(jobId, status);
    }
    
    public Application updateApplicationStatus(Long id, Application.ApplicationStatus status) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Application not found"));
        application.setStatus(status);
        return applicationRepository.save(application);
    }
    
    public void deleteApplication(Long id) {
        applicationRepository.deleteById(id);
    }
    
    public boolean hasApplied(Long jobId, Long applicantId) {
        return applicationRepository.existsByJobIdAndApplicantId(jobId, applicantId);
    }
} 