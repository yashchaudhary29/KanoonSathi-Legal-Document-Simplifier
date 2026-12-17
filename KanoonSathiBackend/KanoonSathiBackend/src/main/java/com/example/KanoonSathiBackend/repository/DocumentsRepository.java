package com.example.KanoonSathiBackend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.KanoonSathiBackend.model.Documents;

public interface DocumentsRepository extends JpaRepository<Documents, Long> {
    List<Documents> findByUserId(Long userId);
}
