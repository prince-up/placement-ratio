package com.placementportal.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrimaryKeyJoinColumn;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Getter
@Setter
@SuperBuilder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "students")
@PrimaryKeyJoinColumn(name = "user_id")
public class Student extends User {

    @Column(nullable = false, length = 20)
    private String enrollmentNo;

    @Column(nullable = false, length = 10)
    private String branch;

    @Column(nullable = false, precision = 3, scale = 2)
    private BigDecimal cgpa;

    @Column(nullable = false)
    private Integer backlogs = 0;

    @Column(length = 60)
    private String phone;

    @Column(length = 250)
    private String address;

    @Column(length = 150)
    private String collegeName;

    @Column(length = 50)
    private String graduationYear;

    @Column(length = 255)
    private String profileImageUrl;

    @OneToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "student_skills", joinColumns = @JoinColumn(name = "student_id"), inverseJoinColumns = @JoinColumn(name = "skill_id"))
    @Builder.Default
    private Set<Skill> skills = new HashSet<>();

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "student_achievements", joinColumns = @JoinColumn(name = "student_id"))
    @Column(name = "achievement", length = 255)
    @Builder.Default
    private List<String> achievements = List.of();
}
