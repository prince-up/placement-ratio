package com.placementportal.service;

import com.placementportal.dto.eligibility.EligibilityCheckResponse;
import com.placementportal.entity.Job;
import com.placementportal.entity.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import org.springframework.stereotype.Service;

@Service
public class EligibilityService {

    public EligibilityCheckResponse check(Student student, Job job) {
        List<String> reasons = new ArrayList<>();
        if (job.getMinCgpa() != null && student.getCgpa().doubleValue() < job.getMinCgpa()) {
            reasons.add("CGPA below requirement");
        }
        if (job.getMaxBacklogs() != null && student.getBacklogs() > job.getMaxBacklogs()) {
            reasons.add("Backlogs exceed limit");
        }
        if (job.getBranchCriteria() != null && !job.getBranchCriteria().isBlank()) {
            String branch = student.getBranch() == null ? "" : student.getBranch().toLowerCase(Locale.ROOT);
            if (!branch.contains(job.getBranchCriteria().toLowerCase(Locale.ROOT))) {
                reasons.add("Branch not eligible");
            }
        }
        Set<String> requiredSkills = job.getRequiredSkills().stream().map(skill -> skill.getName().toLowerCase(Locale.ROOT)).collect(java.util.stream.Collectors.toSet());
        Set<String> studentSkills = student.getSkills().stream().map(skill -> skill.getName().toLowerCase(Locale.ROOT)).collect(java.util.stream.Collectors.toSet());
        requiredSkills.stream().filter(skill -> !studentSkills.contains(skill)).findAny().ifPresent(skill -> reasons.add("Missing skill: " + skill));
        return new EligibilityCheckResponse(reasons.isEmpty(), reasons);
    }
}
