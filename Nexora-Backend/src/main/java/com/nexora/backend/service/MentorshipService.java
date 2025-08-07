package com.nexora.backend.service;

import com.nexora.backend.model.Mentorship;
import com.nexora.backend.model.User;
import com.nexora.backend.repository.MentorshipRepository;
import com.nexora.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MentorshipService {
    
    @Autowired
    private MentorshipRepository mentorshipRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public Mentorship createMentorship(Mentorship mentorship, Long mentorId, Long menteeId) {
        User mentor = userRepository.findById(mentorId)
                .orElseThrow(() -> new RuntimeException("Mentor not found"));
        User mentee = userRepository.findById(menteeId)
                .orElseThrow(() -> new RuntimeException("Mentee not found"));
        
        mentorship.setMentor(mentor);
        mentorship.setMentee(mentee);
        return mentorshipRepository.save(mentorship);
    }
    
    public Optional<Mentorship> getMentorshipById(Long id) {
        return mentorshipRepository.findById(id);
    }
    
    public List<Mentorship> getMentorshipsByMentor(Long mentorId) {
        return mentorshipRepository.findByMentorId(mentorId);
    }
    
    public List<Mentorship> getMentorshipsByMentee(Long menteeId) {
        return mentorshipRepository.findByMenteeId(menteeId);
    }
    
    public List<Mentorship> getMentorshipsByStatus(Mentorship.MentorshipStatus status) {
        return mentorshipRepository.findByStatus(status);
    }
    
    public List<Mentorship> getMentorshipsByMentorAndStatus(Long mentorId, Mentorship.MentorshipStatus status) {
        return mentorshipRepository.findByMentorIdAndStatus(mentorId, status);
    }
    
    public List<Mentorship> getMentorshipsByMenteeAndStatus(Long menteeId, Mentorship.MentorshipStatus status) {
        return mentorshipRepository.findByMenteeIdAndStatus(menteeId, status);
    }
    
    public Mentorship updateMentorshipStatus(Long id, Mentorship.MentorshipStatus status) {
        Mentorship mentorship = mentorshipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mentorship not found"));
        mentorship.setStatus(status);
        return mentorshipRepository.save(mentorship);
    }
    
    public Mentorship updateMentorship(Long id, Mentorship mentorshipDetails) {
        Mentorship mentorship = mentorshipRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Mentorship not found"));
        
        mentorship.setTitle(mentorshipDetails.getTitle());
        mentorship.setDescription(mentorshipDetails.getDescription());
        mentorship.setSkills(mentorshipDetails.getSkills());
        mentorship.setGoals(mentorshipDetails.getGoals());
        mentorship.setStartDate(mentorshipDetails.getStartDate());
        mentorship.setEndDate(mentorshipDetails.getEndDate());
        mentorship.setMeetingLink(mentorshipDetails.getMeetingLink());
        mentorship.setNotes(mentorshipDetails.getNotes());
        
        return mentorshipRepository.save(mentorship);
    }
    
    public void deleteMentorship(Long id) {
        mentorshipRepository.deleteById(id);
    }
} 