package com.example.demo.service;

import com.example.demo.entity.Student;
import java.util.List;

public interface StudentService {
    Student getStudentById(Long id);
    List<Student> findAllStudents();
    Student saveStudent(Student student);
    void deleteStudent(Long id);
}