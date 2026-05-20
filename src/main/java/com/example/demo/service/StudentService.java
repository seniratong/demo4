package com.example.demo.service;

import com.example.demo.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StudentService {
    List<Student> findAll();
    Page<Student> findAll(Pageable pageable);
    Student findById(Long id);
    Student save(Student student);
    void deleteById(Long id);
    // 根据登录用户名（学号）查询学生
    Student findByUsername(String username);
}