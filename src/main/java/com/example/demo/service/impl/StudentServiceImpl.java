package com.example.demo.service.impl;

import com.example.demo.entity.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService {

    // 注入JPA的StudentRepository，自动拥有CRUD方法
    @Autowired
    private StudentRepository studentRepository;

    /**
     * 根据ID查询学生（修复类型转换，用Long类型ID）
     */
    @Override
    public Student getStudentById(Long id) {
        Optional<Student> studentOptional = studentRepository.findById(id);
        return studentOptional.orElse(null);
    }

    /**
     * 查询所有学生
     */
    @Override
    public List<Student> findAllStudents() {
        return studentRepository.findAll();
    }

    /**
     * 添加/更新学生
     */
    @Override
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    /**
     * 删除学生
     */
    @Override
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}