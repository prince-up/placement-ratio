package com.placementportal.dto.eligibility;

import java.util.List;

public record EligibilityCheckResponse(
        boolean eligible,
        List<String> reasons
) {}
