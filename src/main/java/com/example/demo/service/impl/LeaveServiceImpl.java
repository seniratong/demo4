package com.example.demo.service.impl;

import com.example.demo.entity.LeaveApplication;
import com.example.demo.repository.LeaveApplicationRepository;
import com.example.demo.service.LeaveService;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class LeaveServiceImpl implements LeaveService {

    private final LeaveApplicationRepository leaveRepository;

    public LeaveServiceImpl(LeaveApplicationRepository leaveRepository) {
        this.leaveRepository = leaveRepository;
    }

    @Override
    public LeaveApplication apply(LeaveApplication leave) {
        leave.setApplyTime(LocalDateTime.now());
        leave.setStatus("待审批");
        return leaveRepository.save(leave);
    }

    @Override
    public LeaveApplication approve(Long id, boolean approved, String remark) {
        LeaveApplication leave = leaveRepository.findById(id).orElseThrow();
        leave.setStatus(approved ? "已批准" : "已拒绝");
        leave.setApprovalTime(LocalDateTime.now());
        leave.setApproverRemark(remark);
        return leaveRepository.save(leave);
    }

    @Override
    public List<LeaveApplication> findByStudentId(Long studentId) {
        return leaveRepository.findByStudentId(studentId);
    }

    @Override
    public List<LeaveApplication> findAll() {
        return leaveRepository.findAll();
    }

    @Override
    public List<LeaveApplication> findByStatus(String status) {
        return leaveRepository.findByStatus(status);
    }
}