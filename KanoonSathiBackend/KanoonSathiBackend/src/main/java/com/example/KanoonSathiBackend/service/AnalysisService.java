package com.example.KanoonSathiBackend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service; 

import com.example.KanoonSathiBackend.model.Analysis;
import com.example.KanoonSathiBackend.repository.AnalysisRepository;



@Service
public class AnalysisService {
    @Autowired
    private final AnalysisRepository analysisRepository;


    public AnalysisService(AnalysisRepository analysisRepository) {
        this.analysisRepository = analysisRepository;
    }

    public void saveAnalysis(Analysis analysis) {
        analysisRepository.save(analysis);
    }

    public Analysis getAnalysisById(Long id)throws Exception {
        return analysisRepository.findById(id)
        .orElseThrow(()-> new Exception("Analysis not found with id:" + id));
    }

    public List<Analysis> getAllAnalysis() {
        return analysisRepository.findAll();
    }

    public List<Analysis> getAnalysisByDocumentId(Long documentId)throws Exception {
        List<Analysis> analyses = analysisRepository.findByDocumentId(documentId);
        if (analyses.isEmpty()) {
            throw new Exception("Analyses not found with user id: " + documentId);
        }
        return analyses;
    }

    public void deleteAnalysis(Long id) {
        analysisRepository.deleteById(id);
    }
}
