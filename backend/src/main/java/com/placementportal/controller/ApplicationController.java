package com.placementportal.controller;

import com.placementportal.dto.application.ApplicationResponse;
import com.placementportal.entity.Application;
import com.placementportal.service.ApplicationService;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;

    @PostMapping("/jobs/{jobId}")
    public ResponseEntity<ApplicationResponse> apply(Authentication authentication, @PathVariable Long jobId) {
        return ResponseEntity.ok(applicationService.apply(authentication.getName(), jobId));
    }

    @GetMapping("/me")
    public ResponseEntity<List<ApplicationResponse>> me(Authentication authentication) {
        return ResponseEntity.ok(applicationService.applicationsForStudent(authentication.getName()));
    }

    @GetMapping("/job/{jobId}")
    public ResponseEntity<List<ApplicationResponse>> forJob(@PathVariable Long jobId) {
        return ResponseEntity.ok(applicationService.applicationsForJob(jobId));
    }

    @PostMapping("/{applicationId}/status")
    public ResponseEntity<ApplicationResponse> updateStatus(@PathVariable Long applicationId, @RequestParam Application.Status status, @RequestParam(required = false) String remarks) {
        return ResponseEntity.ok(applicationService.updateStatus(applicationId, status, remarks));
    }
}
