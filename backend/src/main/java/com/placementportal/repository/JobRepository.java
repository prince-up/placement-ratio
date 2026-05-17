package com.placementportal.repository;

import com.placementportal.entity.Job;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JobRepository extends JpaRepository<Job, Long> {
    List<Job> findByActiveTrueOrderByApplicationDeadlineAsc();
}
