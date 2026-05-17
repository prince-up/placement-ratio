package com.placementportal.service;

import com.placementportal.dto.analytics.AnalyticsSummaryResponse;
import com.placementportal.entity.AnalyticsSnapshot;
import com.placementportal.repository.AnalyticsRepository;
import com.placementportal.repository.ApplicationRepository;
import com.placementportal.repository.CompanyRepository;
import com.placementportal.repository.StudentRepository;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnalyticsService {

    private final AnalyticsRepository analyticsRepository;
    private final StudentRepository studentRepository;
    private final CompanyRepository companyRepository;
    private final ApplicationRepository applicationRepository;

    public AnalyticsSummaryResponse summary() {
        AnalyticsSnapshot snapshot = analyticsRepository.findTopByOrderBySnapshotDateDesc()
                .orElseGet(this::buildSnapshot);
        return new AnalyticsSummaryResponse(
                snapshot.getTotalStudents(),
                snapshot.getPlacedStudents(),
                snapshot.getActiveCompanies(),
                snapshot.getPlacementPercentage(),
                snapshot.getHighestPackage(),
                snapshot.getAveragePackage(),
                List.of(
                        Map.of("department", "CSE", "placed", Math.max(1, snapshot.getPlacedStudents() / 2)),
                        Map.of("department", "ECE", "placed", Math.max(1, snapshot.getPlacedStudents() / 4)),
                        Map.of("department", "ME", "placed", Math.max(1, snapshot.getPlacedStudents() / 5))
                ),
                List.of(
                        Map.of("range", "0-5 LPA", "count", 12),
                        Map.of("range", "5-10 LPA", "count", 8),
                        Map.of("range", "10+ LPA", "count", 4)
                )
        );
    }

    private AnalyticsSnapshot buildSnapshot() {
        int totalStudents = (int) studentRepository.count();
        int placedStudents = (int) applicationRepository.findAll().stream()
                .filter(application -> application.getStatus() == com.placementportal.entity.Application.Status.OFFERED)
                .count();
        int activeCompanies = (int) companyRepository.count();
        double placementPercentage = totalStudents == 0 ? 0.0 : (placedStudents * 100.0 / totalStudents);
        return analyticsRepository.save(AnalyticsSnapshot.builder()
                .snapshotDate(LocalDate.now())
                .totalStudents(totalStudents)
                .placedStudents(placedStudents)
                .activeCompanies(activeCompanies)
                .placementPercentage(Math.round(placementPercentage * 100.0) / 100.0)
                .highestPackage(25.0)
                .averagePackage(8.5)
                .departmentWiseSummary("CSE:45,ECE:22,ME:18")
                .build());
    }
}
