package com.nexora.backend.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Entity
@Table(name = "courses")
@Data
public class Course {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column
    private String instructor;
    
    @Column
    private String category;
    
    @Column
    private String level;
    
    @Column
    private Integer duration; // in minutes
    
    @Column
    private String thumbnailUrl;
    
    @Column
    private String videoUrl;
    
    @Column
    private String materials;
    
    @Column
    private BigDecimal price = BigDecimal.ZERO;
    
    @Column
    private Boolean isFree = true;
    
    @Column
    private Boolean isPublished = false;
    
    @Column
    private Integer rating;
    
    @Column
    private Integer enrolledCount = 0;
    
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
} 