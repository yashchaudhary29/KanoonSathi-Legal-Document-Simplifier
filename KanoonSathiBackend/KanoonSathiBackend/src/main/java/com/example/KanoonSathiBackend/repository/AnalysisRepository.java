package com.example.KanoonSathiBackend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.KanoonSathiBackend.model.Analysis;

public interface AnalysisRepository extends JpaRepository<Analysis, Long> {
    List<Analysis> findByDocumentId(Long documentId);
}
