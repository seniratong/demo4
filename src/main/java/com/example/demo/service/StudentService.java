package com.example.demo.service;
import com.example.demo.entity.Student;import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StudentService {


    // 根据学号查询（用于打卡验证）
    Student findByStudentNumber(String studentNumber);

    // 分页查询所有学生
    Page<Student> findAll(Pageable pageable);

    // 根据ID查询，返回 Student（不存在返回 null）
    Student findById(Long id);

    // 保存或更新学生
    Student save(Student student);

    // 根据ID删除
    void deleteById(Long id);

    // 查询所有学生（不分页）
    List<Student> findAll();
}