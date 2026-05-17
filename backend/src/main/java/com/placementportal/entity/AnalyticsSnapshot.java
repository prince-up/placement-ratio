package com.placementportal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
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
@Table(name = "analytics")
public class AnalyticsSnapshot {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDate snapshotDate;

    @Column(nullable = false)
    private Integer totalStudents;

    @Column(nullable = false)
    private Integer placedStudents;

    @Column(nullable = false)
    private Integer activeCompanies;

    @Column(nullable = false)
    private Double placementPercentage;

    @Column(nullable = false)
    private Double highestPackage;

    @Column(nullable = false)
    private Double averagePackage;

    @Column(length = 500)
    private String departmentWiseSummary;
}
