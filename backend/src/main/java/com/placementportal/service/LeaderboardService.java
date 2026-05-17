package com.placementportal.service;

import com.placementportal.dto.leaderboard.LeaderboardResponse;
import com.placementportal.repository.LeaderboardRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class LeaderboardService {

    private final LeaderboardRepository leaderboardRepository;

    public List<LeaderboardResponse> topPerformers() {
        return leaderboardRepository.findTop10ByOrderByRankPositionAsc().stream()
                .map(entry -> new LeaderboardResponse(
                        entry.getStudent().getId(),
                        entry.getStudent().getFullName(),
                        entry.getRankPosition(),
                        entry.getPlacementScore(),
                        entry.getInterviewsCleared(),
                        entry.getHighestOaScore()))
                .toList();
    }
}
