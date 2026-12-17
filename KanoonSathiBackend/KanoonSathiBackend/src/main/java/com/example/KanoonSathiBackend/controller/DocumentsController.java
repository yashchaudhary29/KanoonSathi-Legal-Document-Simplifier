package com.example.KanoonSathiBackend.controller;

import org.springframework.web.bind.annotation.*;
import com.example.KanoonSathiBackend.service.DocumentsService;
import com.example.KanoonSathiBackend.model.Documents;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/documents")
@CrossOrigin(origins="*")
public class DocumentsController {
    
    private final DocumentsService documentsService;

    public DocumentsController(DocumentsService documentsService) {
        this.documentsService = documentsService;
    }
    @GetMapping
    public List<Documents> getAllDocuments() {
        return documentsService.getAllDocuments();
    }

    @PostMapping
    public Documents createDocument(@Valid @RequestBody Documents documents) {
        documentsService.saveDocument(documents);
        return documents;
    }

    @GetMapping("/{id}")
    public Documents getDocumentById(@PathVariable Long id) throws Exception {  
        return documentsService.getDocumentById(id);
    }

    @GetMapping("/user/{userId}")
    public List<Documents> getDocumentsByUserId(@PathVariable Long userId) throws Exception {
        return documentsService.getDocumentsByUserId(userId);
    }

    @DeleteMapping("/{id}")
    public void deleteDocument(@PathVariable Long id) {
        documentsService.deleteDocument(id);
    }
    
}
