package com.nexora.backend.dto;

import com.nexora.backend.model.User;
import lombok.Data;
import java.time.LocalDateTime;

@Data
public class UserDto {
    private Long id;
    private String email;
    private String firstName;
    private String lastName;
    private String phone;
    private User.UserRole role;
    private String profilePicture;
    private String bio;
    private String location;
    private String skills;
    private String education;
    private String experience;
    private String portfolioUrl;
    private Boolean isMentor;
    private Boolean isVerified;
    private LocalDateTime createdAt;
    
    public static UserDto fromUser(User user) {
        UserDto dto = new UserDto();
        dto.setId(user.getId());
        dto.setEmail(user.getEmail());
        dto.setFirstName(user.getFirstName());
        dto.setLastName(user.getLastName());
        dto.setPhone(user.getPhone());
        dto.setRole(user.getRole());
        dto.setProfilePicture(user.getProfilePicture());
        dto.setBio(user.getBio());
        dto.setLocation(user.getLocation());
        dto.setSkills(user.getSkills());
        dto.setEducation(user.getEducation());
        dto.setExperience(user.getExperience());
        dto.setPortfolioUrl(user.getPortfolioUrl());
        dto.setIsMentor(user.getIsMentor());
        dto.setIsVerified(user.getIsVerified());
        dto.setCreatedAt(user.getCreatedAt());
        return dto;
    }
} 