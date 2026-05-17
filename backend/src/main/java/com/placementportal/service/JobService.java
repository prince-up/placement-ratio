package com.placementportal.service;

import com.placementportal.dto.job.JobRequest;
import com.placementportal.dto.job.JobResponse;
import com.placementportal.entity.Company;
import com.placementportal.entity.Job;
import com.placementportal.entity.Skill;
import com.placementportal.exception.ResourceNotFoundException;
import com.placementportal.repository.CompanyRepository;
import com.placementportal.repository.JobRepository;
import com.placementportal.repository.SkillRepository;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;
    private final CompanyRepository companyRepository;
    private final SkillRepository skillRepository;
    private final ActivityLogService activityLogService;

    @Transactional
    public JobResponse create(String companyEmail, JobRequest request) {
        Company company = companyRepository.findByEmail(companyEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found"));
        Job job = Job.builder()
                .company(company)
                .title(request.title())
                .role(request.role())
                .description(request.description())
                .packageLpa(request.packageLpa())
                .location(request.location())
                .jobType(request.jobType())
                .branchCriteria(request.branchCriteria())
                .minCgpa(request.minCgpa())
                .maxBacklogs(request.maxBacklogs())
                .applicationDeadline(request.applicationDeadline())
                .oaLink(request.oaLink())
                .requiredSkills(resolveSkills(request.requiredSkills()))
                .active(true)
                .build();
            JobResponse response = map(jobRepository.save(job));
            activityLogService.record(companyEmail, "JOB_CREATE", "Posted job " + response.title());
            return response;
    }

    @Transactional(readOnly = true)
    public List<JobResponse> listActiveJobs() {
        return jobRepository.findByActiveTrueOrderByApplicationDeadlineAsc().stream().map(this::map).toList();
    }

    @Transactional(readOnly = true)
    public JobResponse get(Long id) {
        return map(jobRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Job not found")));
    }

    @Transactional(readOnly = true)
    public List<JobResponse> companyJobs(String companyEmail) {
        Company company = companyRepository.findByEmail(companyEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found"));
        return jobRepository.findAll().stream().filter(job -> job.getCompany().getId().equals(company.getId())).map(this::map).toList();
    }

    private Set<Skill> resolveSkills(Set<String> skills) {
        Set<Skill> resolved = new HashSet<>();
        if (skills == null) {
            return resolved;
        }
        for (String skillName : skills) {
            Skill skill = skillRepository.findByNameIgnoreCase(skillName)
                    .orElseGet(() -> skillRepository.save(Skill.builder().name(skillName).category("General").build()));
            resolved.add(skill);
        }
        return resolved;
    }

    private JobResponse map(Job job) {
        return new JobResponse(
                job.getId(),
                job.getCompany().getId(),
                job.getCompany().getCompanyName(),
                job.getTitle(),
                job.getRole(),
                job.getDescription(),
                job.getPackageLpa(),
                job.getLocation(),
                job.getJobType(),
                job.getBranchCriteria(),
                job.getMinCgpa(),
                job.getMaxBacklogs(),
                job.getApplicationDeadline(),
                job.getOaLink(),
                job.getRequiredSkills().stream().map(Skill::getName).collect(java.util.stream.Collectors.toSet()),
                job.isActive());
    }
}
