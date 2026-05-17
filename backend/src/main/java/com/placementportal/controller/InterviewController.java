package com.placementportal.controller;

import com.placementportal.dto.interview.InterviewResponse;
import com.placementportal.dto.interview.InterviewScheduleByRegistrationRequest;
import com.placementportal.dto.interview.InterviewScheduleRequest;
import com.placementportal.service.InterviewService;
import jakarta.validation.Valid;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.security.core.Authentication;

@RestController
@RequestMapping("/api/interviews")
@RequiredArgsConstructor
public class InterviewController {

    private final InterviewService interviewService;

    @PostMapping
    public ResponseEntity<InterviewResponse> schedule(@Valid @RequestBody InterviewScheduleRequest request) {
        return ResponseEntity.ok(interviewService.schedule(request));
    }

    @PostMapping("/by-registration")
    public ResponseEntity<InterviewResponse> scheduleByRegistration(@Valid @RequestBody InterviewScheduleByRegistrationRequest request) {
        return ResponseEntity.ok(interviewService.scheduleByRegistration(request));
    }

    @GetMapping
    public ResponseEntity<List<InterviewResponse>> all() {
        return ResponseEntity.ok(interviewService.all());
    }

    @GetMapping("/application/{applicationId}")
    public ResponseEntity<InterviewResponse> byApplication(@PathVariable Long applicationId) {
        return ResponseEntity.ok(interviewService.byApplication(applicationId));
    }

    @GetMapping("/me")
    public ResponseEntity<List<InterviewResponse>> myInterviews(Authentication authentication) {
        return ResponseEntity.ok(interviewService.forStudent(authentication.getName()));
    }
}
