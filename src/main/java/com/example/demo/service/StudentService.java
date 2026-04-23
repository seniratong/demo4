package com.example.demo.service;

import com.example.demo.entity.Student;
import org.springframework.data.domain.Page;
import java.util.List;

public interface StudentService {
    Student getStudentById(Long id);

    List<Student> findAllStudents();

    Student saveStudent(Student student);

    void deleteStudent(Long id);

    // 分页查询所有学生
    Page<Student> findStudentPage(Integer pageNum, Integer pageSize);

    // 按班级分页查询学生
    Page<Student> findStudentPageByClass(String className, Integer pageNum, Integer pageSize);

    // ========== 新增：高级动态多条件分页查询 ==========
    Page<Student> findStudentByCondition(String name, String className, Integer pageNum, Integer pageSize);
}