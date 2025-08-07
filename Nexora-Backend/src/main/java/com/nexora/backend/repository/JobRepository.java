package com.nexora.backend.repository;

import com.nexora.backend.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    
    List<Job> findByStatus(Job.JobStatus status);
    
    List<Job> findByType(Job.JobType type);
    
    List<Job> findByCategory(Job.JobCategory category);
    
    List<Job> findByIsInternshipTrue();
    
    List<Job> findByIsRemoteTrue();
    
    List<Job> findByLocationContainingIgnoreCase(String location);
    
    List<Job> findByCompanyContainingIgnoreCase(String company);
    
    List<Job> findByTitleContainingIgnoreCase(String title);
    
    List<Job> findByEmployerId(Long employerId);
    
    List<Job> findBySkillsContainingIgnoreCase(String skill);
} 