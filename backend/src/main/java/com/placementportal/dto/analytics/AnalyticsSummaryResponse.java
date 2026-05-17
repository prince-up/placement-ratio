package com.placementportal.dto.analytics;

import java.util.List;
import java.util.Map;

public record AnalyticsSummaryResponse(
        Integer totalStudents,
        Integer placedStudents,
        Integer activeCompanies,
        Double placementPercentage,
        Double highestPackage,
        Double averagePackage,
        List<Map<String, Object>> departmentWiseAnalytics,
        List<Map<String, Object>> packageDistribution
) {}
