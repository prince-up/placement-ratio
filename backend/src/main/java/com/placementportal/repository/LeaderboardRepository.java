package com.placementportal.repository;

import com.placementportal.entity.LeaderboardEntry;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaderboardRepository extends JpaRepository<LeaderboardEntry, Long> {
    List<LeaderboardEntry> findTop10ByOrderByRankPositionAsc();
}
