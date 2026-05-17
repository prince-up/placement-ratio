package com.placementportal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "applications")
public class Application {

    public enum Status {
        APPLIED,
        SHORTLISTED,
        REJECTED,
        OA_SCHEDULED,
        OA_COMPLETED,
        INTERVIEW_SCHEDULED,
        INTERVIEWED,
        OFFERED,
        REJECTED_AFTER_INTERVIEW
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "job_id", nullable = false)
    private Job job;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private Status status;

    @Column(length = 255)
    private String remarks;

    private LocalDateTime appliedAt;

    private LocalDateTime updatedAt;

    @OneToOne(mappedBy = "application", fetch = FetchType.LAZY)
    private OAResult oaResult;

    @OneToOne(mappedBy = "application", fetch = FetchType.LAZY)
    private Interview interview;
}
