package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/{id}")
    public Result getById(@PathVariable Long id) {
        Student student = studentService.getStudentById(id);
        return Result.success("查询成功", student);
    }

    @GetMapping("/list")
    public Result list() {
        List<Student> studentList = studentService.findAllStudents();
        return Result.success("查询成功", studentList);
    }

    @PostMapping("/save")
    public Result save(@RequestBody Student student) {
        Student savedStudent = studentService.saveStudent(student);
        return Result.success("保存成功", savedStudent);
    }

    @DeleteMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return Result.success("删除成功");
    }
}