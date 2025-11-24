package com.example.fileanalysis.repository;

import com.example.fileanalysis.model.AnalysisResult;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AnalysisRepository extends JpaRepository<AnalysisResult, UUID> {
    Optional<AnalysisResult> findByFileId(UUID fileId);
}