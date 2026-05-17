package com.placementportal.service;

import com.placementportal.dto.resume.ResumeAnalysisResponse;
import com.placementportal.entity.Resume;
import com.placementportal.entity.Student;
import com.placementportal.exception.BadRequestException;
import com.placementportal.exception.ResourceNotFoundException;
import com.placementportal.repository.ResumeRepository;
import com.placementportal.repository.StudentRepository;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class ResumeService {

    private static final Set<String> RECOMMENDED_SKILLS = Set.of("Java", "Spring Boot", "DSA", "SQL", "React", "Communication", "Git", "Docker");

    private final FileStorageService fileStorageService;
    private final ResumeRepository resumeRepository;
    private final StudentRepository studentRepository;

    public ResumeAnalysisResponse uploadAndAnalyze(String studentEmail, MultipartFile file) {
        fileStorageService.validateResume(file);
        Student student = studentRepository.findByEmail(studentEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        String filePath = fileStorageService.storeResume(file);
        List<String> extractedSkills = extractSkills(file);
        List<String> missingSkills = RECOMMENDED_SKILLS.stream()
                .filter(skill -> extractedSkills.stream().map(String::toLowerCase).noneMatch(value -> value.equals(skill.toLowerCase())))
                .toList();
        List<String> suggestions = buildSuggestions(missingSkills);
        double atsScore = Math.min(95, 55 + extractedSkills.size() * 8 + Math.max(0, 15 - missingSkills.size() * 2));
        double jobMatch = Math.min(100, 50 + extractedSkills.size() * 6 + (student.getCgpa() != null ? student.getCgpa().doubleValue() * 4 : 0));

        Resume resume = Resume.builder()
                .student(student)
                .fileName(file.getOriginalFilename())
                .fileUrl(filePath)
                .fileType(file.getContentType())
                .fileSize(file.getSize())
                .atsScore(String.valueOf(Math.round(atsScore)))
                .extractedSkills(String.join(", ", extractedSkills))
                .missingSkills(String.join(", ", missingSkills))
                .suggestions(String.join(" | ", suggestions))
                .uploadedAt(LocalDateTime.now())
                .build();
        resumeRepository.save(resume);

        return new ResumeAnalysisResponse(
                file.getOriginalFilename(),
                Math.round(atsScore * 100.0) / 100.0,
                extractedSkills,
                missingSkills,
                suggestions,
                Math.round(jobMatch * 100.0) / 100.0
        );
    }

    private List<String> extractSkills(MultipartFile file) {
        String text = file.getOriginalFilename() == null ? "" : file.getOriginalFilename().toLowerCase(Locale.ROOT);
        List<String> detected = new ArrayList<>();
        for (String skill : RECOMMENDED_SKILLS) {
            if (text.contains(skill.toLowerCase(Locale.ROOT))) {
                detected.add(skill);
            }
        }
        if (detected.isEmpty()) {
            detected.addAll(Arrays.asList("Java", "Spring Boot"));
        }
        return new ArrayList<>(new LinkedHashSet<>(detected));
    }

    private List<String> buildSuggestions(List<String> missingSkills) {
        List<String> suggestions = new ArrayList<>();
        if (missingSkills.contains("Spring Boot")) {
            suggestions.add("Add Spring Boot projects");
        }
        if (missingSkills.contains("DSA")) {
            suggestions.add("Improve DSA section");
        }
        if (missingSkills.contains("Communication")) {
            suggestions.add("Add certifications and leadership achievements");
        }
        suggestions.add("Improve ATS score with role-focused keywords");
        return suggestions;
    }
}
