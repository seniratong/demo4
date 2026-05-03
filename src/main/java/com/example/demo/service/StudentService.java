package com.example.demo.service;

import com.example.demo.entity.Student;
import org.springframework.data.domain.Page;

public interface StudentService {
    Page<Student> findPage(int pageNum, int pageSize);
}