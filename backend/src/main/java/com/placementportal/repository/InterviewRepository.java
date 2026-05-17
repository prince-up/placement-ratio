package com.placementportal.repository;

import com.placementportal.entity.Interview;
import com.placementportal.entity.Interview.ApprovalStatus;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InterviewRepository extends JpaRepository<Interview, Long> {
    Optional<Interview> findByApplicationId(Long applicationId);
    List<Interview> findByApplicationStudentIdOrderByScheduledAtDesc(Long studentId);
    List<Interview> findByApprovalStatusOrderByScheduledAtAsc(ApprovalStatus approvalStatus);
    List<Interview> findByApprovalStatusAndApplicationStudentIdOrderByScheduledAtDesc(ApprovalStatus approvalStatus, Long studentId);
}
