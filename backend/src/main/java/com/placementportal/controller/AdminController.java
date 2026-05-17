package com.placementportal.controller;

import com.placementportal.dto.interview.InterviewResponse;
import com.placementportal.entity.Company;
import com.placementportal.entity.Student;
import com.placementportal.repository.CompanyRepository;
import com.placementportal.repository.StudentRepository;
import com.placementportal.service.AnalyticsService;
import com.placementportal.service.InterviewService;
import com.placementportal.service.ReportExportService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
public class AdminController {

    private final StudentRepository studentRepository;
    private final CompanyRepository companyRepository;
    private final AnalyticsService analyticsService;
    private final InterviewService interviewService;
    private final ReportExportService reportExportService;

    @GetMapping("/students")
    public ResponseEntity<List<Student>> students() {
        return ResponseEntity.ok(studentRepository.findAll());
    }

    @GetMapping("/companies")
    public ResponseEntity<List<Company>> companies() {
        return ResponseEntity.ok(companyRepository.findAll());
    }

    @GetMapping("/analytics")
    public ResponseEntity<?> analytics() {
        return ResponseEntity.ok(analyticsService.summary());
    }

    @PostMapping("/announcements")
    public ResponseEntity<String> announcement(@RequestBody String message) {
        return ResponseEntity.ok("Announcement queued: " + message);
    }

    @GetMapping("/interviews/pending")
    public ResponseEntity<List<InterviewResponse>> pendingInterviews() {
        return ResponseEntity.ok(interviewService.pendingApprovals());
    }

    @PostMapping("/interviews/{id}/approve")
    public ResponseEntity<InterviewResponse> approveInterview(@PathVariable Long id) {
        return ResponseEntity.ok(interviewService.approve(id));
    }

    @PostMapping("/interviews/{id}/reject")
    public ResponseEntity<InterviewResponse> rejectInterview(@PathVariable Long id) {
        return ResponseEntity.ok(interviewService.reject(id));
    }

    @GetMapping("/reports/excel")
    public ResponseEntity<byte[]> exportExcel() {
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=placement-analytics.xlsx")
                .body(reportExportService.exportAnalyticsExcel());
    }

    @GetMapping("/reports/pdf")
    public ResponseEntity<byte[]> exportPdf() {
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=placement-analytics.pdf")
                .body(reportExportService.exportAnalyticsPdf());
    }
}
