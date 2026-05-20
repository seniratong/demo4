package com.example.demo.service;

import com.example.demo.entity.Attendance;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public interface AttendanceService {
    Attendance findById(Long id);
    Attendance save(Attendance attendance);
    void delete(Long id);
    List<Attendance> findByStudentId(Long studentId);
    Attendance checkIn(Long studentId);
    Attendance getRecord(Long studentId);
    Page<Attendance> findAll(Specification<Attendance> spec, Pageable pageable);
    // 改个名字，避免和带参数的findAll冲突
    List<Attendance> findAllAttendances();
}