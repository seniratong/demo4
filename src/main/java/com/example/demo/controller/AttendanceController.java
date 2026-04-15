package com.example.demo.controller;

import com.example.demo.common.Result;
import com.example.demo.entity.Attendance;
import com.example.demo.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    /**
     * 打卡接口
     */
    @GetMapping("/check/{studentId}")
    public Result check(@PathVariable String studentId) {
        Attendance attendance = attendanceService.checkIn(Long.parseLong(studentId));
        return Result.success("打卡成功", attendance);
    }

    /**
     * 查询学生最新考勤记录
     */
    @GetMapping("/record/{studentId}")
    public Result record(@PathVariable String studentId) {
        Attendance attendance = attendanceService.getRecord(Long.parseLong(studentId));
        return Result.success("查询考勤记录成功", attendance);
    }

    /**
     * 查询所有考勤记录
     */
    @GetMapping("/list")
    public Result list() {
        return Result.success("查询成功", attendanceService.findAll());
    }

    /**
     * 根据ID删除考勤记录
     */
    @GetMapping("/delete/{id}")
    public Result delete(@PathVariable Long id) {
        attendanceService.delete(id);
        return Result.success("删除成功");
    }
}