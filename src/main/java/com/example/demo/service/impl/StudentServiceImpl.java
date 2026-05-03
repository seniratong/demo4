package com.example.demo.service.impl;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;

    @Override
    public Page<Student> findPage(int pageNum, int pageSize) {
        // Spring Data JPA 分页默认从 0 开始，所以要减 1
        PageRequest pageRequest = PageRequest.of(pageNum - 1, pageSize);
        return studentRepository.findAll(pageRequest);
    }
}