package com.placementportal.service;

import com.placementportal.dto.job.JobResponse;
import com.placementportal.dto.student.StudentProfileResponse;
import com.placementportal.dto.student.StudentUpdateRequest;
import com.placementportal.entity.Student;
import com.placementportal.entity.Skill;
import com.placementportal.exception.ResourceNotFoundException;
import com.placementportal.repository.StudentRepository;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final JobService jobService;
    private final EligibilityService eligibilityService;

    @Transactional(readOnly = true)
    public StudentProfileResponse profile(String email) {
        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        return map(student);
    }

    @Transactional
    public StudentProfileResponse update(String email, StudentUpdateRequest request) {
        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        student.setFullName(request.fullName());
        student.setPhone(request.phone());
        student.setAddress(request.address());
        student.setCollegeName(request.collegeName());
        student.setGraduationYear(request.graduationYear());
        student.setCgpa(request.cgpa());
        student.setBacklogs(request.backlogs());
        student.setBranch(request.branch());
        if (request.achievements() != null) {
            student.setAchievements(request.achievements());
        }
        if (request.skills() != null) {
            Set<Skill> skills = new HashSet<>();
            for (String name : request.skills()) {
                skills.add(Skill.builder().name(name).category("General").build());
            }
            student.setSkills(skills);
        }
        return map(studentRepository.save(student));
    }

    @Transactional(readOnly = true)
    public List<JobResponse> eligibleJobs(String email) {
        Student student = studentRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));
        return jobService.listActiveJobs().stream()
                .filter(job -> eligibilityService.check(student, toJobEntity(job)).eligible())
                .toList();
    }

    private com.placementportal.entity.Job toJobEntity(JobResponse jobResponse) {
        com.placementportal.entity.Job job = new com.placementportal.entity.Job();
        job.setId(jobResponse.id());
        job.setBranchCriteria(jobResponse.branchCriteria());
        job.setMinCgpa(jobResponse.minCgpa());
        job.setMaxBacklogs(jobResponse.maxBacklogs());
        Set<Skill> skills = new HashSet<>();
        if (jobResponse.requiredSkills() != null) {
            for (String name : jobResponse.requiredSkills()) {
                skills.add(Skill.builder().name(name).category("General").build());
            }
        }
        job.setRequiredSkills(skills);
        return job;
    }

    private StudentProfileResponse map(Student student) {
        return new StudentProfileResponse(
                student.getId(),
                student.getFullName(),
                student.getEmail(),
                student.getEnrollmentNo(),
                student.getBranch(),
                student.getCgpa(),
                student.getBacklogs(),
                student.getPhone(),
                student.getCollegeName(),
                student.getGraduationYear(),
                student.getAchievements(),
                student.getSkills().stream().map(Skill::getName).collect(java.util.stream.Collectors.toSet()),
                89.5,
                12
        );
    }
}
