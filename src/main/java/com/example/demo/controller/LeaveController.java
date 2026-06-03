package com.example.demo.controller;

import com.example.demo.entity.LeaveApplication;
import com.example.demo.entity.Student;
import com.example.demo.service.CourseService;
import com.example.demo.service.LeaveService;
import com.example.demo.service.StudentService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Controller
@RequestMapping("/leave")
public class LeaveController {

    private final LeaveService leaveService;
    private final StudentService studentService;
    private final CourseService courseService;

    // 构造器注入
    public LeaveController(LeaveService leaveService, StudentService studentService, CourseService courseService) {
        this.leaveService = leaveService;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    // 学生端：显示请假申请表单
    @GetMapping("/apply")
    public String applyForm(Model model, Authentication auth) {
        String username = auth.getName();
        Student student = studentService.findByStudentNumber(username);
        if (student == null) {
            return "redirect:/index?error=未找到学生信息";
        }
        model.addAttribute("student", student);
        model.addAttribute("courses", courseService.findAll());
        model.addAttribute("leave", new LeaveApplication());
        return "leave/apply";
    }

    // 学生端：提交请假申请
    @PostMapping("/apply")
    public String apply(LeaveApplication leave,
                        @RequestParam("studentId") Long studentId,
                        RedirectAttributes redirectAttributes) {
        // 验证请假时间不能是过去
        if (leave.getEndTime().isBefore(LocalDateTime.now())) {
            redirectAttributes.addFlashAttribute("error", "不能请假过去的日期");
            return "redirect:/leave/apply";
        }
        // 验证请假时长不超过3天
        long days = java.time.Duration.between(leave.getStartTime(), leave.getEndTime()).toDays();
        if (days > 3) {
            redirectAttributes.addFlashAttribute("error", "请假时间不能超过3天");
            return "redirect:/leave/apply";
        }
        leave.setStudentId(studentId);
        leaveService.apply(leave);
        redirectAttributes.addFlashAttribute("success", "请假申请已提交，请等待审批");
        return "redirect:/leave/myLeaves";
    }

    // 学生端：查看自己的请假记录
    @GetMapping("/myLeaves")
    public String myLeaves(Authentication auth, Model model) {
        String username = auth.getName();
        Student student = studentService.findByStudentNumber(username);
        if (student == null) {
            return "redirect:/index";
        }
        model.addAttribute("leaves", leaveService.findByStudentId(student.getId()));
        return "leave/myLeaves";
    }

    // 教师/管理员端：查看所有待审批的请假
    @GetMapping("/pending")
    public String pendingLeaves(Model model) {
        model.addAttribute("leaves", leaveService.findByStatus("待审批"));
        return "leave/pending";
    }

    // 教师/管理员端：审批请假
    @PostMapping("/approve/{id}")
    public String approve(@PathVariable Long id,
                          @RequestParam boolean approved,
                          @RequestParam(required = false) String remark,
                          RedirectAttributes redirectAttributes) {
        leaveService.approve(id, approved, remark);
        redirectAttributes.addFlashAttribute("success", "审批完成");
        return "redirect:/leave/pending";
    }

    // 所有请假记录（管理员可见）
    @GetMapping("/all")
    public String allLeaves(Model model) {
        model.addAttribute("leaves", leaveService.findAll());
        return "leave/all";
    }
}