package com.nexora.backend.dto;

import com.nexora.backend.model.Job;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class JobDto {
    private Long id;
    private Long employerId;
    private String employerName;
    private String title;
    private String description;
    private String company;
    private String location;
    private Job.JobType type;
    private Job.JobCategory category;
    private String requirements;
    private String responsibilities;
    private String benefits;
    private BigDecimal salaryMin;
    private BigDecimal salaryMax;
    private String salaryCurrency;
    private String experienceLevel;
    private String skills;
    private Boolean isRemote;
    private Boolean isInternship;
    private Job.JobStatus status;
    private LocalDateTime applicationDeadline;
    private LocalDateTime createdAt;
    
    public static JobDto fromJob(Job job) {
        JobDto dto = new JobDto();
        dto.setId(job.getId());
        dto.setEmployerId(job.getEmployer().getId());
        dto.setEmployerName(job.getEmployer().getFirstName() + " " + job.getEmployer().getLastName());
        dto.setTitle(job.getTitle());
        dto.setDescription(job.getDescription());
        dto.setCompany(job.getCompany());
        dto.setLocation(job.getLocation());
        dto.setType(job.getType());
        dto.setCategory(job.getCategory());
        dto.setRequirements(job.getRequirements());
        dto.setResponsibilities(job.getResponsibilities());
        dto.setBenefits(job.getBenefits());
        dto.setSalaryMin(job.getSalaryMin());
        dto.setSalaryMax(job.getSalaryMax());
        dto.setSalaryCurrency(job.getSalaryCurrency());
        dto.setExperienceLevel(job.getExperienceLevel());
        dto.setSkills(job.getSkills());
        dto.setIsRemote(job.getIsRemote());
        dto.setIsInternship(job.getIsInternship());
        dto.setStatus(job.getStatus());
        dto.setApplicationDeadline(job.getApplicationDeadline());
        dto.setCreatedAt(job.getCreatedAt());
        return dto;
    }
} 