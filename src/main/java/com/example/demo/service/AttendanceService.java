package com.example.demo.service;

import com.example.demo.entity.Attendance;

public interface AttendanceService {
    Attendance checkIn(String studentId);
    Attendance getRecord(String studentId);
}