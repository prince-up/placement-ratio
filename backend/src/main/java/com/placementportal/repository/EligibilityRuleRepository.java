package com.placementportal.repository;

import com.placementportal.entity.EligibilityRule;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EligibilityRuleRepository extends JpaRepository<EligibilityRule, Long> {
    List<EligibilityRule> findByJobId(Long jobId);
}
