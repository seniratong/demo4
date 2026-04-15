package com.example.demo.service;

import com.example.demo.entity.Attendance;
import java.util.List;

public interface AttendanceService {
    List<Attendance> findAll();
    Attendance findById(Long id);
    Attendance save(Attendance attendance);
    void delete(Long id);
    List<Attendance> findByStudentId(Long studentId);

    // 打卡方法参数改为Long，和实现类一致
    Attendance checkIn(Long studentId);
    Attendance getRecord(Long studentId);
}