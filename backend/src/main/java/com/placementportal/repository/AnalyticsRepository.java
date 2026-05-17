package com.placementportal.repository;

import com.placementportal.entity.AnalyticsSnapshot;
import java.time.LocalDate;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AnalyticsRepository extends JpaRepository<AnalyticsSnapshot, Long> {
    Optional<AnalyticsSnapshot> findTopByOrderBySnapshotDateDesc();
    Optional<AnalyticsSnapshot> findBySnapshotDate(LocalDate snapshotDate);
}
