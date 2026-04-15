package com.example.demo.controller;

import com.example.demo.entity.Attendance;
import com.example.demo.service.AttendanceService;
import com.example.demo.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @GetMapping("/attendance/check/{studentId}")
    public Object check(@PathVariable String studentId) {
        Attendance attendance = attendanceService.checkIn(studentId);
        return Result.success("打卡成功", attendance);
    }

    @GetMapping("/attendance/record/{studentId}")
    public Object record(@PathVariable String studentId) {
        Attendance attendance = attendanceService.getRecord(studentId);
        return Result.success("查询考勤记录成功", attendance);
    }
}