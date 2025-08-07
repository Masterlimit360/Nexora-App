package com.nexora.backend.service;

import com.nexora.backend.model.User;
import com.nexora.backend.repository.UserRepository;
import com.nexora.backend.dto.UserDto;
import org.springframework.beans.factory.annotation.Autowired;
import com.nexora.backend.util.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    public UserDto createUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepository.save(user);
        return UserDto.fromUser(savedUser);
    }
    
    public Optional<UserDto> getUserById(Long id) {
        return userRepository.findById(id)
                .map(UserDto::fromUser);
    }
    
    public Optional<UserDto> getUserByEmail(String email) {
        return userRepository.findByEmail(email)
                .map(UserDto::fromUser);
    }
    
    public List<UserDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(UserDto::fromUser)
                .collect(Collectors.toList());
    }
    
    public List<UserDto> getUsersByRole(User.UserRole role) {
        return userRepository.findByRole(role).stream()
                .map(UserDto::fromUser)
                .collect(Collectors.toList());
    }
    
    public List<UserDto> getMentors() {
        return userRepository.findByIsMentorTrue().stream()
                .map(UserDto::fromUser)
                .collect(Collectors.toList());
    }
    
    public List<UserDto> searchUsersBySkill(String skill) {
        return userRepository.findBySkillsContainingIgnoreCase(skill).stream()
                .map(UserDto::fromUser)
                .collect(Collectors.toList());
    }
    
    public List<UserDto> searchUsersByLocation(String location) {
        return userRepository.findByLocationContainingIgnoreCase(location).stream()
                .map(UserDto::fromUser)
                .collect(Collectors.toList());
    }
    
    public UserDto updateUser(Long id, User userDetails) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        user.setFirstName(userDetails.getFirstName());
        user.setLastName(userDetails.getLastName());
        user.setPhone(userDetails.getPhone());
        user.setBio(userDetails.getBio());
        user.setLocation(userDetails.getLocation());
        user.setSkills(userDetails.getSkills());
        user.setEducation(userDetails.getEducation());
        user.setExperience(userDetails.getExperience());
        user.setPortfolioUrl(userDetails.getPortfolioUrl());
        user.setIsMentor(userDetails.getIsMentor());
        
        User updatedUser = userRepository.save(user);
        return UserDto.fromUser(updatedUser);
    }
    
    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
    
    public boolean existsByEmail(String email) {
        return userRepository.existsByEmail(email);
    }
} 