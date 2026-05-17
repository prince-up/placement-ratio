package com.placementportal.dto.resume;

import java.util.List;

public record ResumeAnalysisResponse(
        String fileName,
        Double atsScore,
        List<String> extractedSkills,
        List<String> missingSkills,
        List<String> suggestions,
        Double jobMatchPercentage
) {}
