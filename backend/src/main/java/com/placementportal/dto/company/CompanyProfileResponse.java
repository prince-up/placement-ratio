package com.placementportal.dto.company;

public record CompanyProfileResponse(
        Long id,
        String fullName,
        String email,
        String companyName,
        String website,
        String industry,
        String contactPerson,
        String contactNumber,
        String description
) {}
