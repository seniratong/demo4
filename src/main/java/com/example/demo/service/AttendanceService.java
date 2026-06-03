package com.example.demo.service;

import com.example.demo.entity.Attendance;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface AttendanceService {
    // 原有方法
    Attendance findById(Long id);
    Attendance save(Attendance attendance);
    void delete(Long id);
    List<Attendance> findByStudentId(Long studentId);
    Attendance checkIn(Long studentId);
    Attendance getRecord(Long studentId);
    List<Attendance> findAllAttendances();
    Page<Attendance> findAll(Specification<Attendance> spec, Pageable pageable);

    // 新增：批量导入
    ImportResult importFromExcel(String filePath);

    // 新增：统计方法
    long countByDateRange(LocalDateTime start, LocalDateTime end);
    long countByStatusAndDateRange(String status, LocalDateTime start, LocalDateTime end);
    List<StatisticsDetail> statisticsByPeriod(LocalDate start, LocalDate end, String groupBy);
}