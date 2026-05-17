package com.placementportal.repository;

import com.placementportal.entity.OAResult;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OAResultRepository extends JpaRepository<OAResult, Long> {
    Optional<OAResult> findByApplicationId(Long applicationId);
}
