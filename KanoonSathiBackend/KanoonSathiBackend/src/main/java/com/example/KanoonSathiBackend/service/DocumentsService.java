package com.example.KanoonSathiBackend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.KanoonSathiBackend.model.Documents;
import com.example.KanoonSathiBackend.repository.DocumentsRepository;

@Service
public class DocumentsService {
    @Autowired
    private final DocumentsRepository documentsRepository;    

    
    public DocumentsService(DocumentsRepository documentsRepository) {
        this.documentsRepository = documentsRepository;
    }

    public void saveDocument(Documents document) {
        documentsRepository.save(document);
    }

    public Documents getDocumentById(Long id)throws Exception {
        return documentsRepository.findById(id)
        .orElseThrow(() -> new Exception("Document not found with id: " + id));
    }

    public List<Documents> getAllDocuments() {
        return documentsRepository.findAll();
    }

    public List<Documents> getDocumentsByUserId(Long userId) {
    return documentsRepository.findByUserId(userId);
}

    public void deleteDocument(Long id) {
        documentsRepository.deleteById(id);
    }


}
