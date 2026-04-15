package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "attendance")
public class Attendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 学生ID：Long类型，和Repository方法匹配
    @Column(name = "student_id", nullable = false)
    private Long studentId;

    // 学生姓名
    @Column(name = "student_name", length = 50)
    private String studentName;

    // 考勤状态
    @Column(name = "status", length = 20)
    private String status;

    // 考勤时间：LocalDateTime类型
    @Column(name = "attendance_time", nullable = false)
    private LocalDateTime attendanceTime;

    // 无参构造（JPA必须）
    public Attendance() {}

    // Getter & Setter
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getStudentId() { return studentId; }
    public void setStudentId(Long studentId) { this.studentId = studentId; }

    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getAttendanceTime() { return attendanceTime; }
    public void setAttendanceTime(LocalDateTime attendanceTime) { this.attendanceTime = attendanceTime; }
}