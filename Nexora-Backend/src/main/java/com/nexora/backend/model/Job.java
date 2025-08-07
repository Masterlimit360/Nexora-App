package com.nexora.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Entity
@Table(name = "jobs")
@Data
public class Job {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne
    @JoinColumn(name = "employer_id", nullable = false)
    private User employer;
    
    @Column(nullable = false)
    private String title;
    
    @Column(nullable = false, columnDefinition = "TEXT")
    private String description;
    
    @Column(nullable = false)
    private String company;
    
    @Column(nullable = false)
    private String location;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobType type;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobCategory category;
    
    @Column
    private String requirements;
    
    @Column
    private String responsibilities;
    
    @Column
    private String benefits;
    
    @Column
    private BigDecimal salaryMin;
    
    @Column
    private BigDecimal salaryMax;
    
    @Column
    private String salaryCurrency = "USD";
    
    @Column
    private String experienceLevel;
    
    @Column
    private String skills;
    
    @Column
    private Boolean isRemote = false;
    
    @Column
    private Boolean isInternship = false;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private JobStatus status = JobStatus.ACTIVE;
    
    @Column
    private LocalDateTime applicationDeadline;
    
    @Column
    private LocalDateTime createdAt;
    
    @Column
    private LocalDateTime updatedAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }
    
    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
    
    public enum JobType {
        FULL_TIME, PART_TIME, CONTRACT, INTERNSHIP, FREELANCE
    }
    
    public enum JobCategory {
        TECHNOLOGY, MARKETING, SALES, DESIGN, ENGINEERING, 
        FINANCE, HEALTHCARE, EDUCATION, OTHER
    }
    
    public enum JobStatus {
        ACTIVE, CLOSED, DRAFT, ARCHIVED
    }
} 