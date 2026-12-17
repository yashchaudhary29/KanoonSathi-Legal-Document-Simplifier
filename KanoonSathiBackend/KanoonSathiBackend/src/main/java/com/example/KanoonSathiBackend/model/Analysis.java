package com.example.KanoonSathiBackend.model;


import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "analysis")
public class Analysis {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length=500)
    @Size(max = 500, message = "Summary in Hindi must be less than 500 characters")
    private String summaryHindi;

    @Column(length=500)
    @Size(max = 500, message = "Red flags must be less than 500 characters")
    private String redFlags;

    private LocalDate ImportDates;

    @NotNull(message = "Document ID is mandatory")
    private Long documentId;

    public Analysis() {
    }

    public Analysis(String summaryHindi, String redFlags, LocalDate ImportDates, Long documentId) {
        this.summaryHindi = summaryHindi;
        this.redFlags = redFlags;
        this.ImportDates = ImportDates;
        this.documentId = documentId;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }

    public String getSummaryHindi() {
        return summaryHindi;
    }
    public void setSummaryHindi(String summaryHindi) {
        this.summaryHindi = summaryHindi;
    }


    public String getRedFlags() {
        return redFlags;
    }

    public void setRedFlags(String redFlags) {
        this.redFlags = redFlags;
    }

    public LocalDate getImportDates() {
        return ImportDates;
    }

    public void setImportDates(LocalDate ImportDates) {
        this.ImportDates = ImportDates;
    }

    public Long getDocumentId() {
        return documentId;
    }

    public void setDocumentId(Long documentId) {
        this.documentId = documentId;
    }
}