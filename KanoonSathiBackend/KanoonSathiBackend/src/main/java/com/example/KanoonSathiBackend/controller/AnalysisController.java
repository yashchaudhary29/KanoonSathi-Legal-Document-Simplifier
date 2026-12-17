package com.example.KanoonSathiBackend.controller;

import java.util.List;
import org.springframework.web.bind.annotation.*;
import com.example.KanoonSathiBackend.model.Analysis;
import com.example.KanoonSathiBackend.service.AiAnalysisService;
import com.example.KanoonSathiBackend.service.AnalysisService;


@RestController
@RequestMapping("/analysis")
@CrossOrigin(origins="*")
public class AnalysisController {

    private final AnalysisService analysisService;
    private final AiAnalysisService aiAnalysisService;

    public AnalysisController(AnalysisService analysisService, AiAnalysisService aiAnalysisService) {
        this.analysisService = analysisService;
        this.aiAnalysisService=aiAnalysisService;
    }

   @PostMapping
    public Analysis createAnalysis(@RequestBody Analysis input) {
        String docText = input.getSummaryHindi() != null ? input.getSummaryHindi() : "";

        Analysis aiResult = aiAnalysisService.generateAnalysis(
                input.getDocumentId(),
                "DOCUMENT",
                docText
        );

        analysisService.saveAnalysis(aiResult);
        return aiResult;
    }

    @GetMapping
    public List<Analysis> getAllAnalyses() {
        return analysisService.getAllAnalysis();
    }

    @GetMapping("/document/{documentId}")
    public List<Analysis> getAnalysisByDocumentId(@PathVariable Long documentId) throws Exception {
        return analysisService.getAnalysisByDocumentId(documentId);
    }

    @DeleteMapping("/{id}")
    public void deleteAnalysis(@PathVariable Long id) {
        analysisService.deleteAnalysis(id);
    }
}