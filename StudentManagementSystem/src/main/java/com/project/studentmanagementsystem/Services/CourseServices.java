package com.project.studentmanagementsystem.Services;

import com.project.studentmanagementsystem.Entity.Course;
import com.project.studentmanagementsystem.Repository.CourseRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseServices {
    @Autowired
    private CourseRepository courseRepository;

    public Course saveDetails(Course course) {
        return courseRepository.save(course);
    }
    public List<Course> findAllCourses() {
        return courseRepository.findAll();
    }
    @Transactional
    public Course updateDetails(Long id, Course course) {
        Course existingCourse = courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
        existingCourse.setDescription(course.getDescription());
        return existingCourse;
    }
    @Transactional
    public Course deleteDetails(Long id) {
        Course existingCourse = courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Course not found"));
        courseRepository.delete(existingCourse);
        return existingCourse;
    }
}
