package com.placementportal.controller;

import com.placementportal.dto.company.CompanyProfileResponse;
import com.placementportal.dto.job.JobRequest;
import com.placementportal.dto.job.JobResponse;
import com.placementportal.service.CompanyService;
import com.placementportal.service.JobService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/company")
@RequiredArgsConstructor
public class CompanyController {

    private final CompanyService companyService;
    private final JobService jobService;

    @GetMapping("/profile")
    public ResponseEntity<CompanyProfileResponse> profile(Authentication authentication) {
        return ResponseEntity.ok(companyService.profile(authentication.getName()));
    }

    @PostMapping("/jobs")
    public ResponseEntity<JobResponse> createJob(Authentication authentication, @Valid @RequestBody JobRequest request) {
        return ResponseEntity.ok(jobService.create(authentication.getName(), request));
    }

    @GetMapping("/jobs")
    public ResponseEntity<List<JobResponse>> jobs(Authentication authentication) {
        return ResponseEntity.ok(jobService.companyJobs(authentication.getName()));
    }
}
