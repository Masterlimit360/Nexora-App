package com.nexora.backend.repository;

import com.nexora.backend.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
    
    List<Course> findByIsPublishedTrue();
    
    List<Course> findByIsFreeTrue();
    
    List<Course> findByCategory(String category);
    
    List<Course> findByLevel(String level);
    
    List<Course> findByInstructor(String instructor);
    
    List<Course> findByTitleContainingIgnoreCase(String title);
    
    List<Course> findByDescriptionContainingIgnoreCase(String description);
} 