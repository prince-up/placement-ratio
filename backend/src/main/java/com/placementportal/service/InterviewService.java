package com.placementportal.service;

import com.placementportal.dto.interview.InterviewResponse;
import com.placementportal.dto.interview.InterviewScheduleByRegistrationRequest;
import com.placementportal.dto.interview.InterviewScheduleRequest;
import com.placementportal.entity.Application;
import com.placementportal.entity.Interview;
import com.placementportal.entity.Interview.ApprovalStatus;
import com.placementportal.entity.Job;
import com.placementportal.entity.Student;
import com.placementportal.exception.ResourceNotFoundException;
import com.placementportal.repository.ApplicationRepository;
import com.placementportal.repository.JobRepository;
import com.placementportal.repository.InterviewRepository;
import com.placementportal.repository.StudentRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class InterviewService {

    private final InterviewRepository interviewRepository;
    private final ApplicationRepository applicationRepository;
    private final StudentRepository studentRepository;
    private final JobRepository jobRepository;
    private final NotificationService notificationService;

    @Transactional
    public InterviewResponse schedule(InterviewScheduleRequest request) {
        Application application = applicationRepository.findById(request.applicationId())
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));
        Interview interview = Interview.builder()
                .application(application)
                .scheduledAt(request.scheduledAt())
                .meetingLink(request.meetingLink())
                .interviewerName(request.interviewerName())
                .roundName(request.roundName())
                .status(Interview.Status.SCHEDULED)
            .approvalStatus(ApprovalStatus.PENDING)
                .build();
            InterviewResponse response = map(interviewRepository.save(interview));
            notificationService.create(
                application.getStudent().getId(),
                "Interview scheduled",
                "Your interview for " + application.getJob().getTitle() + " is waiting for admin approval.",
                "INTERVIEW"
            );
            return response;
    }

            @Transactional
            public InterviewResponse scheduleByRegistration(InterviewScheduleByRegistrationRequest request) {
            Student student = studentRepository.findByEnrollmentNo(request.enrollmentNo())
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
            Job job = jobRepository.findById(request.jobId())
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));
            Application application = applicationRepository.findByStudentIdAndJobId(student.getId(), job.getId())
                .orElseThrow(() -> new ResourceNotFoundException("Application not found for this registration number and job"));

            Interview interview = Interview.builder()
                .application(application)
                .scheduledAt(request.scheduledAt())
                .meetingLink(request.meetingLink())
                .interviewerName(request.interviewerName())
                .roundName(request.roundName())
                .status(Interview.Status.SCHEDULED)
                .approvalStatus(ApprovalStatus.PENDING)
                .build();
            InterviewResponse response = map(interviewRepository.save(interview));
            notificationService.create(
                student.getId(),
                "Interview scheduled",
                "Your interview for " + job.getTitle() + " is waiting for admin approval.",
                "INTERVIEW"
            );
            return response;
            }

    @Transactional
    public InterviewResponse approve(Long interviewId) {
        Interview interview = interviewRepository.findById(interviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Interview not found"));
        interview.setApprovalStatus(ApprovalStatus.APPROVED);
        InterviewResponse response = map(interviewRepository.save(interview));
        notificationService.create(
            interview.getApplication().getStudent().getId(),
            "Interview approved",
            "Your interview for " + interview.getApplication().getJob().getTitle() + " has been approved by the admin.",
            "INTERVIEW"
        );
        return response;
    }

    @Transactional
    public InterviewResponse reject(Long interviewId) {
        Interview interview = interviewRepository.findById(interviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Interview not found"));
        interview.setApprovalStatus(ApprovalStatus.REJECTED);
        InterviewResponse response = map(interviewRepository.save(interview));
        notificationService.create(
            interview.getApplication().getStudent().getId(),
            "Interview rejected",
            "Your interview for " + interview.getApplication().getJob().getTitle() + " was rejected by the admin.",
            "INTERVIEW"
        );
        return response;
    }

            @Transactional(readOnly = true)
    public List<InterviewResponse> all() {
        return interviewRepository.findAll().stream().map(this::map).toList();
    }

    @Transactional(readOnly = true)
    public List<InterviewResponse> pendingApprovals() {
        return interviewRepository.findByApprovalStatusOrderByScheduledAtAsc(ApprovalStatus.PENDING)
                .stream().map(this::map).toList();
    }

            @Transactional(readOnly = true)
    public InterviewResponse byApplication(Long applicationId) {
        return interviewRepository.findByApplicationId(applicationId).map(this::map)
                .orElseThrow(() -> new ResourceNotFoundException("Interview not found"));
    }

            @Transactional(readOnly = true)
            public List<InterviewResponse> forStudent(String email) {
            Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
                return interviewRepository.findByApplicationStudentIdOrderByScheduledAtDesc(student.getId())
                    .stream().map(this::map).toList();
            }

    private InterviewResponse map(Interview interview) {
        return new InterviewResponse(
                interview.getId(),
                interview.getApplication().getId(),
                interview.getScheduledAt(),
                interview.getMeetingLink(),
                interview.getInterviewerName(),
                interview.getRoundName(),
                interview.getStatus(),
                interview.getApprovalStatus(),
                interview.getFeedback());
    }
}
