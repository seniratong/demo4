package com.example.demo.service.impl;

import com.example.demo.entity.Attendance;
import com.example.demo.repository.AttendanceRepository;
import com.example.demo.service.AttendanceService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;

    public AttendanceServiceImpl(AttendanceRepository attendanceRepository) {
        this.attendanceRepository = attendanceRepository;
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

    @Override
    public Attendance checkIn(Long studentId) {
        Attendance attendance = new Attendance();
        attendance.setStudentId(studentId);
        attendance.setStudentName("禹启硕");
        attendance.setStatus("已打卡");
        attendance.setAttendanceTime(LocalDateTime.now());
        return attendanceRepository.save(attendance);
    }

    @Override
    public Attendance getRecord(Long studentId) {
        List<Attendance> records = attendanceRepository.findByStudentId(studentId);
        return records.isEmpty() ? null : records.get(records.size() - 1);
    }

    @Override
    public Page<Attendance> findAll(Specification<Attendance> spec, Pageable pageable) {
        return attendanceRepository.findAll(spec, pageable);
    }

    @Override
    public List<Attendance> findAllAttendances() {
        return attendanceRepository.findAll();
    }
}