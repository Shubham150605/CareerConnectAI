package com.careerconnect.careerconnectai.repository;

import com.careerconnect.careerconnectai.entity.Student;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

@Repository
public class StudentRepository {

    private final Map<String, Student> students = new HashMap<>();

    public Student save(Student student) {
        students.put(student.getStudentId(), student);
        return student;
    }

    public Student findById(String studentId) {
        return students.get(studentId);
    }

    public Collection<Student> findAll() {
        return students.values();
    }

    public void deleteById(String studentId) {
        students.remove(studentId);
    }
}
