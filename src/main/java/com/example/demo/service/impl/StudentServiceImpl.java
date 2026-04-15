package com.example.demo.service.impl;

import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    @Override
    public Student getStudentById(String id) {
        Student student = new Student();
        student.setId(id);
        student.setName("禹启硕");
        student.setClazz("24级计科三班");
        student.setMajor("计算机科学与技术");
        return student;
    }
}