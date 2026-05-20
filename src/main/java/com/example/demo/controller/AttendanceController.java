package com.example.demo.controller;

import com.example.demo.entity.Attendance;
import com.example.demo.entity.Student;
import com.example.demo.service.AttendanceService;
import com.example.demo.service.StudentService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDateTime;
import java.time.LocalTime;

@Controller
@RequestMapping("/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;
    private final StudentService studentService;

    private static final LocalTime CLASS_START_TIME = LocalTime.of(8, 0);

    public AttendanceController(AttendanceService attendanceService, StudentService studentService) {
        this.attendanceService = attendanceService;
        this.studentService = studentService;
    }

    @GetMapping("/checkIn")
    public String checkInPage() {
        return "attendance/checkIn";
    }

    @PostMapping("/checkIn")
    public String checkIn(Authentication authentication, Model model) {
        try {
            String username = authentication.getName();
            Student student = studentService.findByUsername(username);

            if (student == null) {
                model.addAttribute("error", "请先在学生管理中添加你的信息");
                return "attendance/checkIn";
            }

            Attendance attendance = new Attendance();
            attendance.setStudentId(student.getId());
            attendance.setStudentName(student.getName());
            attendance.setAttendanceTime(LocalDateTime.now());

            LocalTime now = LocalTime.now();
            attendance.setStatus(now.isAfter(CLASS_START_TIME) ? "LATE" : "NORMAL");

            attendanceService.save(attendance);
            model.addAttribute("success", "打卡成功！状态：" + (attendance.getStatus().equals("NORMAL") ? "正常" : "迟到"));
        } catch (Exception e) {
            model.addAttribute("error", "打卡失败：" + e.getMessage());
        }
        return "attendance/checkIn";
    }

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("records", attendanceService.findAllAttendances());
        return "attendance/list";
    }
}