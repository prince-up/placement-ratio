package com.placementportal.dto.leaderboard;

public record LeaderboardResponse(
        Long studentId,
        String studentName,
        Integer rankPosition,
        Double placementScore,
        Integer interviewsCleared,
        Double highestOaScore
) {}
