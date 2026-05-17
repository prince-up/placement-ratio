package com.placementportal.controller;

import com.placementportal.dto.job.JobResponse;
import com.placementportal.dto.interview.InterviewResponse;
import com.placementportal.dto.resume.ResumeAnalysisResponse;
import com.placementportal.dto.student.StudentProfileResponse;
import com.placementportal.dto.student.StudentUpdateRequest;
import com.placementportal.service.ApplicationService;
import com.placementportal.service.JobService;
import com.placementportal.service.InterviewService;
import com.placementportal.service.ResumeService;
import com.placementportal.service.StudentService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;
    private final JobService jobService;
    private final ApplicationService applicationService;
    private final InterviewService interviewService;
    private final ResumeService resumeService;

    @GetMapping("/profile")
    public ResponseEntity<StudentProfileResponse> profile(Authentication authentication) {
        return ResponseEntity.ok(studentService.profile(authentication.getName()));
    }

    @PutMapping("/profile")
    public ResponseEntity<StudentProfileResponse> update(Authentication authentication, @Valid @RequestBody StudentUpdateRequest request) {
        return ResponseEntity.ok(studentService.update(authentication.getName(), request));
    }

    @GetMapping("/jobs/eligible")
    public ResponseEntity<List<JobResponse>> eligibleJobs(Authentication authentication) {
        return ResponseEntity.ok(studentService.eligibleJobs(authentication.getName()));
    }

    @GetMapping("/applications")
    public ResponseEntity<?> applications(Authentication authentication) {
        return ResponseEntity.ok(applicationService.applicationsForStudent(authentication.getName()));
    }

    @GetMapping("/interviews")
    public ResponseEntity<List<InterviewResponse>> interviews(Authentication authentication) {
        return ResponseEntity.ok(interviewService.forStudent(authentication.getName()));
    }

    @PostMapping(value = "/resume/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ResumeAnalysisResponse> uploadResume(Authentication authentication, @RequestParam("file") MultipartFile file) {
        return ResponseEntity.ok(resumeService.uploadAndAnalyze(authentication.getName(), file));
    }
}
