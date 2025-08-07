package com.nexora.backend.repository;

import com.nexora.backend.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    
    List<Application> findByApplicantId(Long applicantId);
    
    List<Application> findByJobId(Long jobId);
    
    List<Application> findByStatus(Application.ApplicationStatus status);
    
    List<Application> findByApplicantIdAndStatus(Long applicantId, Application.ApplicationStatus status);
    
    List<Application> findByJobIdAndStatus(Long jobId, Application.ApplicationStatus status);
    
    boolean existsByJobIdAndApplicantId(Long jobId, Long applicantId);
} 