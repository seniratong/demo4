package com.example.demo.service;

import com.example.demo.entity.LeaveApplication;
import java.util.List;

public interface LeaveService {
    LeaveApplication apply(LeaveApplication leave);
    LeaveApplication approve(Long id, boolean approved, String remark);
    List<LeaveApplication> findByStudentId(Long studentId);
    List<LeaveApplication> findAll();
    List<LeaveApplication> findByStatus(String status);
}