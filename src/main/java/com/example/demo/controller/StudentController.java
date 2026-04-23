package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // 根据ID查询
    @GetMapping("/{id}")
    public Result<Student> getById(@PathVariable Long id){
        return Result.success(studentService.getStudentById(id));
    }

    // 查询全部学生
    @GetMapping("/list")
    public Result<List<Student>> list(){
        return Result.success(studentService.findAllStudents());
    }

    // 新增学生
    @PostMapping
    public Result<Student> save(@RequestBody Student student){
        return Result.success(studentService.saveStudent(student));
    }

    // 删除学生
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id){
        studentService.deleteStudent(id);
        return Result.success();
    }

    // 无条件分页查询
    @GetMapping("/page")
    public Result<Page<Student>> page(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    ){
        Page<Student> pageData = studentService.findStudentPage(pageNum, pageSize);
        return Result.success(pageData);
    }

    // 班级条件分页查询
    @GetMapping("/page/class")
    public Result<Page<Student>> pageByClass(
            @RequestParam String className,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    ){
        Page<Student> pageData = studentService.findStudentPageByClass(className, pageNum, pageSize);
        return Result.success(pageData);
    }

    // ========== 高级动态多条件分页查询 ==========
    @GetMapping("/page/condition")
    public Result<Page<Student>> conditionPage(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String className,
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize
    ){
        Page<Student> pageData = studentService.findStudentByCondition(name, className, pageNum, pageSize);
        return Result.success(pageData);
    }
}