package com.placementportal.service;

import com.placementportal.dto.company.CompanyProfileResponse;
import com.placementportal.entity.Company;
import com.placementportal.exception.ResourceNotFoundException;
import com.placementportal.repository.CompanyRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CompanyService {

    private final CompanyRepository companyRepository;

    public CompanyProfileResponse profile(String email) {
        Company company = companyRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found"));
        return new CompanyProfileResponse(
                company.getId(),
                company.getFullName(),
                company.getEmail(),
                company.getCompanyName(),
                company.getWebsite(),
                company.getIndustry(),
                company.getContactPerson(),
                company.getContactNumber(),
                company.getDescription());
    }
}
