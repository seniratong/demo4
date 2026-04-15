package com.example.demo.repository;

import com.example.demo.entity.Attendance;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AttendanceRepository extends BaseRepository<Attendance, Long> {
    // 方法命名规则：根据学生ID查询，参数为Long
    List<Attendance> findByStudentId(Long studentId);
}