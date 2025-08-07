package com.nexora.backend.repository;

import com.nexora.backend.model.Mentorship;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MentorshipRepository extends JpaRepository<Mentorship, Long> {
    
    List<Mentorship> findByMentorId(Long mentorId);
    
    List<Mentorship> findByMenteeId(Long menteeId);
    
    List<Mentorship> findByStatus(Mentorship.MentorshipStatus status);
    
    List<Mentorship> findByMentorIdAndStatus(Long mentorId, Mentorship.MentorshipStatus status);
    
    List<Mentorship> findByMenteeIdAndStatus(Long menteeId, Mentorship.MentorshipStatus status);
} 