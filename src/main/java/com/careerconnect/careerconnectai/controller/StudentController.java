package com.careerconnect.careerconnectai.controller;

import com.careerconnect.careerconnectai.entity.Student;
import com.careerconnect.careerconnectai.service.StudentService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    @PostMapping
    public Student registerStudent(@Valid @RequestBody Student student) {
        return service.registerStudent(student);
    }

    @GetMapping("/{id}")
    public Student getStudent(@PathVariable String id) {
        return service.getStudentById(id);
    }

    @GetMapping
    public Collection<Student> getAllStudents() {
        return service.getAllStudents();
    }

    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable String id) {
        service.deleteStudent(id);
        return "Student deleted successfully.";
    }
}
