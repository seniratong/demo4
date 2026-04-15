package com.example.demo.service.impl;

import com.example.demo.entity.Attendance;
import com.example.demo.repository.AttendanceRepository;
import com.example.demo.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    // 标准CRUD方法
    @Override
    public List<Attendance> findAll() {
        return attendanceRepository.findAll();
    }

    @Override
    public Attendance findById(Long id) {
        Optional<Attendance> attendanceOptional = attendanceRepository.findById(id);
        return attendanceOptional.orElse(null);
    }

    @Override
    public Attendance save(Attendance attendance) {
        return attendanceRepository.save(attendance);
    }

    @Override
    public void delete(Long id) {
        attendanceRepository.deleteById(id);
    }

    @Override
    public List<Attendance> findByStudentId(Long studentId) {
        return attendanceRepository.findByStudentId(studentId);
    }

    // 自定义打卡方法
    @Override
    public Attendance checkIn(Long studentId) {
        Attendance attendance = new Attendance();
        attendance.setStudentId(studentId); // 直接传Long，无需转换
        attendance.setStudentName("禹启硕");
        attendance.setStatus("已打卡");
        attendance.setAttendanceTime(LocalDateTime.now());
        return attendanceRepository.save(attendance);
    }

    @Override
    public Attendance getRecord(Long studentId) {
        List<Attendance> list = attendanceRepository.findByStudentId(studentId);
        if (list.isEmpty()) {
            return null;
        }
        return list.get(list.size() - 1); // 返回最新一条
    }
}