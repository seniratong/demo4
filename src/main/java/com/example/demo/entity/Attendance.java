package com.example.demo.entity;

import java.time.LocalDateTime;

public class Attendance {

    private String studentId;
    private String studentName;
    private String status;
    private LocalDateTime time;

    public Attendance() {
    }

    public Attendance(String studentId, String studentName, String status, LocalDateTime time) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.status = status;
        this.time = time;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }
}