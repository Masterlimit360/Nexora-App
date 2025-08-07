package com.nexora.backend.controller;

import com.nexora.backend.model.Mentorship;
import com.nexora.backend.service.MentorshipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/mentorships")
@CrossOrigin(origins = "*")
public class MentorshipController {
    
    @Autowired
    private MentorshipService mentorshipService;
    
    @PostMapping
    public ResponseEntity<Mentorship> createMentorship(@RequestBody Mentorship mentorship, 
                                                      @RequestParam Long mentorId, 
                                                      @RequestParam Long menteeId) {
        try {
            Mentorship createdMentorship = mentorshipService.createMentorship(mentorship, mentorId, menteeId);
            return ResponseEntity.ok(createdMentorship);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Mentorship> getMentorshipById(@PathVariable Long id) {
        Optional<Mentorship> mentorship = mentorshipService.getMentorshipById(id);
        return mentorship.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/mentor/{mentorId}")
    public ResponseEntity<List<Mentorship>> getMentorshipsByMentor(@PathVariable Long mentorId) {
        List<Mentorship> mentorships = mentorshipService.getMentorshipsByMentor(mentorId);
        return ResponseEntity.ok(mentorships);
    }
    
    @GetMapping("/mentee/{menteeId}")
    public ResponseEntity<List<Mentorship>> getMentorshipsByMentee(@PathVariable Long menteeId) {
        List<Mentorship> mentorships = mentorshipService.getMentorshipsByMentee(menteeId);
        return ResponseEntity.ok(mentorships);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Mentorship>> getMentorshipsByStatus(@PathVariable String status) {
        try {
            Mentorship.MentorshipStatus mentorshipStatus = Mentorship.MentorshipStatus.valueOf(status.toUpperCase());
            List<Mentorship> mentorships = mentorshipService.getMentorshipsByStatus(mentorshipStatus);
            return ResponseEntity.ok(mentorships);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/mentor/{mentorId}/status/{status}")
    public ResponseEntity<List<Mentorship>> getMentorshipsByMentorAndStatus(@PathVariable Long mentorId, 
                                                                          @PathVariable String status) {
        try {
            Mentorship.MentorshipStatus mentorshipStatus = Mentorship.MentorshipStatus.valueOf(status.toUpperCase());
            List<Mentorship> mentorships = mentorshipService.getMentorshipsByMentorAndStatus(mentorId, mentorshipStatus);
            return ResponseEntity.ok(mentorships);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/mentee/{menteeId}/status/{status}")
    public ResponseEntity<List<Mentorship>> getMentorshipsByMenteeAndStatus(@PathVariable Long menteeId, 
                                                                          @PathVariable String status) {
        try {
            Mentorship.MentorshipStatus mentorshipStatus = Mentorship.MentorshipStatus.valueOf(status.toUpperCase());
            List<Mentorship> mentorships = mentorshipService.getMentorshipsByMenteeAndStatus(menteeId, mentorshipStatus);
            return ResponseEntity.ok(mentorships);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/{id}/status")
    public ResponseEntity<Mentorship> updateMentorshipStatus(@PathVariable Long id, 
                                                           @RequestParam String status) {
        try {
            Mentorship.MentorshipStatus mentorshipStatus = Mentorship.MentorshipStatus.valueOf(status.toUpperCase());
            Mentorship updatedMentorship = mentorshipService.updateMentorshipStatus(id, mentorshipStatus);
            return ResponseEntity.ok(updatedMentorship);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Mentorship> updateMentorship(@PathVariable Long id, @RequestBody Mentorship mentorshipDetails) {
        try {
            Mentorship updatedMentorship = mentorshipService.updateMentorship(id, mentorshipDetails);
            return ResponseEntity.ok(updatedMentorship);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMentorship(@PathVariable Long id) {
        mentorshipService.deleteMentorship(id);
        return ResponseEntity.ok().build();
    }
} 