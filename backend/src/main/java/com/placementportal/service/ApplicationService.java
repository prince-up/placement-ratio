package com.placementportal.service;

import com.placementportal.dto.application.ApplicationResponse;
import com.placementportal.entity.Application;
import com.placementportal.entity.Job;
import com.placementportal.entity.Student;
import com.placementportal.exception.BadRequestException;
import com.placementportal.exception.ResourceNotFoundException;
import com.placementportal.repository.ApplicationRepository;
import com.placementportal.repository.JobRepository;
import com.placementportal.repository.StudentRepository;
import java.time.LocalDateTime;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final StudentRepository studentRepository;
    private final JobRepository jobRepository;

    @Transactional
    public ApplicationResponse apply(String studentEmail, Long jobId) {
        Student student = studentRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        Job job = jobRepository.findById(jobId).orElseThrow(() -> new ResourceNotFoundException("Job not found"));
        applicationRepository.findByStudentIdAndJobId(student.getId(), job.getId()).ifPresent(existing -> {
            throw new BadRequestException("Application already exists");
        });
        Application application = Application.builder()
                .student(student)
                .job(job)
                .status(Application.Status.APPLIED)
                .remarks("Applied successfully")
                .appliedAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
        return map(applicationRepository.save(application));
    }

    @Transactional(readOnly = true)
    public List<ApplicationResponse> applicationsForStudent(String email) {
        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        return applicationRepository.findByStudentId(student.getId()).stream().map(this::map).toList();
    }

    @Transactional
    public ApplicationResponse updateStatus(Long applicationId, Application.Status status, String remarks) {
        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));
        application.setStatus(status);
        application.setRemarks(remarks);
        application.setUpdatedAt(LocalDateTime.now());
        return map(applicationRepository.save(application));
    }

    @Transactional(readOnly = true)
    public List<ApplicationResponse> applicationsForJob(Long jobId) {
        return applicationRepository.findByJobId(jobId).stream().map(this::map).toList();
    }

    private ApplicationResponse map(Application application) {
        return new ApplicationResponse(
                application.getId(),
                application.getStudent().getId(),
                application.getStudent().getFullName(),
                application.getJob().getId(),
                application.getJob().getTitle(),
                application.getStatus(),
                application.getRemarks(),
                application.getAppliedAt(),
                application.getUpdatedAt());
    }
}
