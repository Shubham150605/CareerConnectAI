package com.careerconnect.careerconnectai.service;

import com.careerconnect.careerconnectai.entity.Student;
import com.careerconnect.careerconnectai.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Collection;

@Service
public class StudentService {

    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Student registerStudent(Student student) {
        return repository.save(student);
    }

    public Student getStudentById(String studentId) {
        return repository.findById(studentId);
    }

    public Collection<Student> getAllStudents() {
        return repository.findAll();
    }

    public void deleteStudent(String studentId) {
        repository.deleteById(studentId);
    }
}