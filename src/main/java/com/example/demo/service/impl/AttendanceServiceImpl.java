package com.example.demo.service.impl;

import com.example.demo.entity.Attendance;
import com.example.demo.service.AttendanceService;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    @Override
    public Attendance checkIn(String studentId) {
        return new Attendance(
                studentId,
                "禹启硕",
                "已打卡",
                LocalDateTime.now()
        );
    }

    @Override
    public Attendance getRecord(String studentId) {
        return new Attendance(
                studentId,
                "禹启硕",
                "正常",
                LocalDateTime.now()
        );
    }
}