package com.example.demo.controller;

import com.example.demo.entity.Attendance;
import com.example.demo.entity.Student;
import com.example.demo.service.AttendanceService;
import com.example.demo.service.StudentService;
import com.example.demo.service.ImportResult;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import jakarta.servlet.http.HttpServletResponse;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Controller
@RequestMapping("/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;
    private final StudentService studentService;

    @Value("${file.upload.path:./uploads/}")
    private String uploadPath;

    private static final LocalTime CLASS_START_TIME = LocalTime.of(8, 0);

    public AttendanceController(AttendanceService attendanceService, StudentService studentService) {
        this.attendanceService = attendanceService;
        this.studentService = studentService;
    }

    // ========== 原有方法 ==========
    @GetMapping("/checkIn")
    public String checkInPage() {
        return "attendance/checkIn";
    }

    @PostMapping("/checkIn")
    public String checkIn(@RequestParam("studentNumber") String studentNumber, Model model) {
        try {
            Student student = studentService.findByStudentNumber(studentNumber);
            if (student == null) {
                model.addAttribute("error", "学号不存在，打卡失败！请确认学号是否正确。");
                return "attendance/checkIn";
            }

            Attendance attendance = new Attendance();
            attendance.setStudentId(student.getId());
            attendance.setStudentName(student.getName());
            attendance.setAttendanceTime(LocalDateTime.now());

            LocalTime now = LocalTime.now();
            attendance.setStatus(now.isAfter(CLASS_START_TIME) ? "LATE" : "NORMAL");

            attendanceService.save(attendance);

            String statusText = attendance.getStatus().equals("NORMAL") ? "正常" : "迟到";
            model.addAttribute("success", String.format("打卡成功！学生：%s（学号：%s），状态：%s",
                    student.getName(), studentNumber, statusText));
        } catch (Exception e) {
            model.addAttribute("error", "打卡失败：" + e.getMessage());
        }
        return "attendance/checkIn";
    }

    @GetMapping("/list")
    public String list(Model model) {
        model.addAttribute("records", attendanceService.findAllAttendances());
        return "attendance/list";
    }

    // ========== 批量导入相关 ==========
    @GetMapping("/import")
    public String importPage() {
        return "attendance/import";
    }

    @PostMapping("/import")
    public String importFile(@RequestParam("file") MultipartFile file, RedirectAttributes redirectAttributes) {
        if (file.isEmpty()) {
            redirectAttributes.addFlashAttribute("error", "请选择文件");
            return "redirect:/attendance/import";
        }

        String filename = file.getOriginalFilename();
        if (filename == null || (!filename.endsWith(".xlsx") && !filename.endsWith(".xls"))) {
            redirectAttributes.addFlashAttribute("error", "文件格式错误，请上传 .xlsx 或 .xls 文件");
            return "redirect:/attendance/import";
        }

        if (file.getSize() > 10 * 1024 * 1024) {
            redirectAttributes.addFlashAttribute("error", "文件大小超过10MB");
            return "redirect:/attendance/import";
        }

        try {
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdirs();

            String filePath = uploadPath + System.currentTimeMillis() + "_" + filename;
            file.transferTo(new File(filePath));

            ImportResult result = attendanceService.importFromExcel(filePath);
            new File(filePath).delete(); // 删除临时文件

            String msg = String.format("导入完成：成功 %d 条，失败 %d 条", result.getSuccessCount(), result.getFailCount());
            if (result.getFailCount() > 0) {
                redirectAttributes.addFlashAttribute("error", msg);
            } else {
                redirectAttributes.addFlashAttribute("success", msg);
            }
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "导入失败：" + e.getMessage());
        }
        return "redirect:/attendance/import";
    }

    @GetMapping("/template")
    public void downloadTemplate(HttpServletResponse response) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("考勤模板");
        Row header = sheet.createRow(0);
        String[] columns = {"学号", "学生姓名", "打卡时间(yyyy-MM-dd HH:mm:ss)", "状态(正常/迟到)"};
        for (int i = 0; i < columns.length; i++) {
            header.createCell(i).setCellValue(columns[i]);
        }
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=attendance_template.xlsx");
        workbook.write(response.getOutputStream());
        workbook.close();
    }

    // ========== 统计查询相关 ==========
    @GetMapping("/statistics")
    public String statistics(@RequestParam(required = false) String startDate,
                             @RequestParam(required = false) String endDate,
                             @RequestParam(defaultValue = "day") String groupBy,
                             Model model) {
        LocalDate start = (startDate != null && !startDate.isEmpty()) ? LocalDate.parse(startDate) : LocalDate.now().minusMonths(1);
        LocalDate end = (endDate != null && !endDate.isEmpty()) ? LocalDate.parse(endDate) : LocalDate.now();

        long totalCount = attendanceService.countByDateRange(start.atStartOfDay(), end.atTime(23, 59, 59));
        long normalCount = attendanceService.countByStatusAndDateRange("NORMAL", start.atStartOfDay(), end.atTime(23, 59, 59));
        long lateCount = attendanceService.countByStatusAndDateRange("LATE", start.atStartOfDay(), end.atTime(23, 59, 59));
        double attendanceRate = totalCount == 0 ? 0 : (double) normalCount / totalCount * 100;

        model.addAttribute("totalCount", totalCount);
        model.addAttribute("normalCount", normalCount);
        model.addAttribute("lateCount", lateCount);
        model.addAttribute("attendanceRate", String.format("%.2f", attendanceRate));
        model.addAttribute("startDate", start);
        model.addAttribute("endDate", end);
        model.addAttribute("groupBy", groupBy);
        model.addAttribute("statDetails", attendanceService.statisticsByPeriod(start, end, groupBy));

        return "attendance/statistics";
    }

    // ========== 数据导出功能 ==========
    @GetMapping("/export")
    public void exportAttendance(HttpServletResponse response) throws IOException {
        List<Attendance> list = attendanceService.findAllAttendances();
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("考勤记录");
        Row header = sheet.createRow(0);
        String[] columns = {"ID", "学生ID", "学生姓名", "打卡时间", "状态"};
        for (int i = 0; i < columns.length; i++) {
            header.createCell(i).setCellValue(columns[i]);
        }
        int rowNum = 1;
        for (Attendance a : list) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(a.getId());
            row.createCell(1).setCellValue(a.getStudentId());
            row.createCell(2).setCellValue(a.getStudentName());
            row.createCell(3).setCellValue(a.getAttendanceTime().toString());
            row.createCell(4).setCellValue(a.getStatus().equals("NORMAL") ? "正常" : "迟到");
        }
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setHeader("Content-Disposition", "attachment; filename=attendance_export.xlsx");
        workbook.write(response.getOutputStream());
        workbook.close();
    }
}