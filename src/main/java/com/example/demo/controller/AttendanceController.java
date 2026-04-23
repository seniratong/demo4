package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.Attendance;
import com.example.demo.service.AttendanceService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    // 学生打卡
    @GetMapping("/check/{studentId}")
    public Result<Attendance> check(@PathVariable String studentId) {
        Attendance attendance = attendanceService.checkIn(Long.parseLong(studentId));
        return Result.success("打卡成功", attendance);
    }

    // 查询学生最新考勤记录
    @GetMapping("/record/{studentId}")
    public Result<Attendance> record(@PathVariable String studentId) {
        Attendance attendance = attendanceService.getRecord(Long.parseLong(studentId));
        return Result.success("查询成功", attendance);
    }
}