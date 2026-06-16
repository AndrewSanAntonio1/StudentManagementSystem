package com.project.studentmanagementsystem.Controller;

import com.project.studentmanagementsystem.Entity.Student;
import com.project.studentmanagementsystem.Services.StudentServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {
    @Autowired
    private StudentServices studentServices;

    @PostMapping("/addStudent")
    public Student postStudent(@RequestBody Student student) {
        return studentServices.saveDetails(student);
    }
    @GetMapping("/getStudents")
    public List<Student> getStudents() {
        return studentServices.getAllStudents();
    }
    @GetMapping("/getStudentsById/{id}")
    public Student getStudentById(@PathVariable Long id) {
        return studentServices.getStudentById(id);
    }
    @PutMapping("/updateStudentById/{id}")
    public Student updateStudentById(@PathVariable Long id, @RequestBody Student student) {
        return studentServices.updateStudentById(id,student);
    }
    @DeleteMapping("/deleteStudentById/{id}")
    public Student deleteStudentById(@PathVariable Long id) {
        return studentServices.deleteStudentById(id);
    }
}
