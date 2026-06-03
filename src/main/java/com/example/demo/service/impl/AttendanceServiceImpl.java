package com.example.demo.service.impl;

import com.example.demo.entity.Attendance;
import com.example.demo.entity.Student;
import com.example.demo.repository.AttendanceRepository;
import com.example.demo.repository.StudentRepository;
import com.example.demo.service.AttendanceService;
import com.example.demo.service.ImportResult;
import com.example.demo.service.StatisticsDetail;
import org.apache.poi.ss.usermodel.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.io.FileInputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final StudentRepository studentRepository;

    public AttendanceServiceImpl(AttendanceRepository attendanceRepository, StudentRepository studentRepository) {
        this.attendanceRepository = attendanceRepository;
        this.studentRepository = studentRepository;
    }

    // ========== 原有方法实现（保持不变） ==========
    @Override
    public Attendance findById(Long id) {
        return attendanceRepository.findById(id).orElse(null);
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
    public List<Attendance> findAllAttendances() {
        return attendanceRepository.findAll();
    }

    @Override
    public Page<Attendance> findAll(Specification<Attendance> spec, Pageable pageable) {
        return attendanceRepository.findAll(spec, pageable);
    }

    // ========== 新增：批量导入实现 ==========
    @Override
    @Transactional
    public ImportResult importFromExcel(String filePath) {
        ImportResult result = new ImportResult();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = WorkbookFactory.create(fis)) {

            Sheet sheet = workbook.getSheetAt(0);
            // 假设第一行为标题行，从第二行开始读取
            for (int i = 1; i <= sheet.getLastRowNum(); i++) {
                Row row = sheet.getRow(i);
                if (row == null) continue;

                try {
                    // 读取单元格内容
                    String studentNumber = getCellString(row.getCell(0));
                    String studentName = getCellString(row.getCell(1));
                    String timeStr = getCellString(row.getCell(2));
                    String statusStr = getCellString(row.getCell(3));

                    // 基本校验
                    if (studentNumber.isEmpty() || timeStr.isEmpty()) {
                        result.incrementFail();
                        continue;
                    }

                    // 查找学生（通过学号）
                    Student student = studentRepository.findByStudentNumber(studentNumber);
                    if (student == null) {
                        result.incrementFail();
                        continue;
                    }

                    LocalDateTime attendanceTime = LocalDateTime.parse(timeStr, formatter);
                    String status = "NORMAL";
                    if (statusStr.contains("迟到") || "LATE".equalsIgnoreCase(statusStr)) {
                        status = "LATE";
                    } else if (statusStr.contains("正常") || "NORMAL".equalsIgnoreCase(statusStr)) {
                        status = "NORMAL";
                    }

                    Attendance attendance = new Attendance();
                    attendance.setStudentId(student.getId());
                    attendance.setStudentName(student.getName());
                    attendance.setAttendanceTime(attendanceTime);
                    attendance.setStatus(status);

                    attendanceRepository.save(attendance);
                    result.incrementSuccess();
                } catch (Exception e) {
                    result.incrementFail();
                    // 可记录日志
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    private String getCellString(Cell cell) {
        if (cell == null) return "";
        switch (cell.getCellType()) {
            case STRING: return cell.getStringCellValue().trim();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getLocalDateTimeCellValue().toString();
                }
                return String.valueOf((long) cell.getNumericCellValue());
            default: return "";
        }
    }

    // ========== 新增：统计方法实现 ==========
    @Override
    public long countByDateRange(LocalDateTime start, LocalDateTime end) {
        return attendanceRepository.countByAttendanceTimeBetween(start, end);
    }

    @Override
    public long countByStatusAndDateRange(String status, LocalDateTime start, LocalDateTime end) {
        return attendanceRepository.countByStatusAndAttendanceTimeBetween(status, start, end);
    }

    @Override
    public List<StatisticsDetail> statisticsByPeriod(LocalDate start, LocalDate end, String groupBy) {
        List<Attendance> all = attendanceRepository.findByAttendanceTimeBetween(start.atStartOfDay(), end.atTime(23, 59, 59));
        if (all.isEmpty()) return new ArrayList<>();

        Map<String, List<Attendance>> grouped;
        if ("week".equalsIgnoreCase(groupBy)) {
            grouped = all.stream().collect(Collectors.groupingBy(a -> {
                LocalDate date = a.getAttendanceTime().toLocalDate();
                int week = date.get(java.time.temporal.WeekFields.ISO.weekOfWeekBasedYear());
                return date.getYear() + "-W" + week;
            }));
        } else if ("month".equalsIgnoreCase(groupBy)) {
            grouped = all.stream().collect(Collectors.groupingBy(a -> a.getAttendanceTime().format(DateTimeFormatter.ofPattern("yyyy-MM"))));
        } else { // day
            grouped = all.stream().collect(Collectors.groupingBy(a -> a.getAttendanceTime().toLocalDate().toString()));
        }

        List<StatisticsDetail> details = new ArrayList<>();
        for (Map.Entry<String, List<Attendance>> entry : grouped.entrySet()) {
            long total = entry.getValue().size();
            long normal = entry.getValue().stream().filter(a -> "NORMAL".equals(a.getStatus())).count();
            long late = total - normal;
            double rate = total == 0 ? 0 : (double) normal / total * 100;
            details.add(new StatisticsDetail(entry.getKey(), total, normal, late, rate));
        }
        details.sort(Comparator.comparing(StatisticsDetail::getPeriod));
        return details;
    }
}