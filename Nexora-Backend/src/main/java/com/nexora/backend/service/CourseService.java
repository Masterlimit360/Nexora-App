package com.nexora.backend.service;

import com.nexora.backend.model.Course;
import com.nexora.backend.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    
    @Autowired
    private CourseRepository courseRepository;
    
    public Course createCourse(Course course) {
        return courseRepository.save(course);
    }
    
    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }
    
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }
    
    public List<Course> getPublishedCourses() {
        return courseRepository.findByIsPublishedTrue();
    }
    
    public List<Course> getFreeCourses() {
        return courseRepository.findByIsFreeTrue();
    }
    
    public List<Course> getCoursesByCategory(String category) {
        return courseRepository.findByCategory(category);
    }
    
    public List<Course> getCoursesByLevel(String level) {
        return courseRepository.findByLevel(level);
    }
    
    public List<Course> getCoursesByInstructor(String instructor) {
        return courseRepository.findByInstructor(instructor);
    }
    
    public List<Course> searchCoursesByTitle(String title) {
        return courseRepository.findByTitleContainingIgnoreCase(title);
    }
    
    public List<Course> searchCoursesByDescription(String description) {
        return courseRepository.findByDescriptionContainingIgnoreCase(description);
    }
    
    public Course updateCourse(Long id, Course courseDetails) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        
        course.setTitle(courseDetails.getTitle());
        course.setDescription(courseDetails.getDescription());
        course.setInstructor(courseDetails.getInstructor());
        course.setCategory(courseDetails.getCategory());
        course.setLevel(courseDetails.getLevel());
        course.setDuration(courseDetails.getDuration());
        course.setThumbnailUrl(courseDetails.getThumbnailUrl());
        course.setVideoUrl(courseDetails.getVideoUrl());
        course.setMaterials(courseDetails.getMaterials());
        course.setPrice(courseDetails.getPrice());
        course.setIsFree(courseDetails.getIsFree());
        course.setIsPublished(courseDetails.getIsPublished());
        course.setRating(courseDetails.getRating());
        course.setEnrolledCount(courseDetails.getEnrolledCount());
        
        return courseRepository.save(course);
    }
    
    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }
    
    public void incrementEnrolledCount(Long courseId) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));
        course.setEnrolledCount(course.getEnrolledCount() + 1);
        courseRepository.save(course);
    }
} 