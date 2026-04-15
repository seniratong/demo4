package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/hello")
    public Object hello() {
        return Result.success("欢迎来到班级考勤管理系统");
    }

    @GetMapping("/student/{id}")
    public Object getStudent(@PathVariable String id) {
        Student student = studentService.getStudentById(id);
        return Result.success("查询学生信息成功", student);
    }
}