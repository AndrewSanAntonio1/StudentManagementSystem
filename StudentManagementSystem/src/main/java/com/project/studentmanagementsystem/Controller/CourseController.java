package com.project.studentmanagementsystem.Controller;

import com.project.studentmanagementsystem.Entity.Course;
import com.project.studentmanagementsystem.Services.CourseServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CourseController {
    @Autowired
    private CourseServices courseServices;

    @PostMapping("/addCourse")
    public Course postCourse(@RequestBody Course course) {
        return courseServices.saveDetails(course);
    }
    @GetMapping("/getCourse")
    public List<Course> getCourse() {
        return courseServices.findAllCourses();
    }
    @PutMapping("/updateCourseById/{id}")
    public Course updateCourseById(@PathVariable Long id, @RequestBody Course course) {
        return courseServices.updateDetails(id, course);
    }
    @DeleteMapping("/deleteCourseById/{id}")
    public Course deleteCourseById(@PathVariable Long id) {
        return courseServices.deleteDetails(id);
    }
}
