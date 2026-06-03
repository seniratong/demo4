package com.example.demo.repository;

import com.example.demo.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long>, JpaSpecificationExecutor<Attendance> {
    List<Attendance> findByStudentId(Long studentId);

    // 批量导入时可能用到
    boolean existsByStudentIdAndAttendanceTimeBetween(Long studentId, LocalDateTime start, LocalDateTime end);

    // ========== 统计方法 ==========
    long countByAttendanceTimeBetween(LocalDateTime start, LocalDateTime end);
    long countByStatusAndAttendanceTimeBetween(String status, LocalDateTime start, LocalDateTime end);
    List<Attendance> findByAttendanceTimeBetween(LocalDateTime start, LocalDateTime end);

    // 可选：分组统计原生SQL
    @Query("SELECT FUNCTION('DATE', a.attendanceTime) as date, COUNT(a) FROM Attendance a WHERE a.attendanceTime BETWEEN :start AND :end GROUP BY FUNCTION('DATE', a.attendanceTime)")
    List<Object[]> countGroupByDate(@Param("start") LocalDateTime start, @Param("end") LocalDateTime end);
}