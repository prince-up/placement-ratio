package com.placementportal.repository;

import com.placementportal.entity.Resume;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ResumeRepository extends JpaRepository<Resume, Long> {
    List<Resume> findByStudentIdOrderByUploadedAtDesc(Long studentId);
}
