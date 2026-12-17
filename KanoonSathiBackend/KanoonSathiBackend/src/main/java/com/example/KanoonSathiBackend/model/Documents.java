package com.example.KanoonSathiBackend.model;


import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "documents")
public class Documents {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "File name is mandatory")
    private String fileName;

    
    private String type;

    @NotNull(message = "Upload date is mandatory")
    private LocalDate uploadDate;

    @NotNull(message = "User ID is mandatory")
    private Long userId;

    public Documents() {
    }   

    public Documents(String fileName, String type, LocalDate uploadDate, Long userId) {
        this.fileName = fileName;
        this.type = type;
        this.uploadDate = uploadDate;
        this.userId = userId;
    }
    // Getters and Setters
    public Long getId() {
        return id;
    }   
    public void setId(Long id){
        this.id=id;
    }

    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public String getType() {
        return type;
    }

    
    public void setType(String type) {
        this.type = type;
    }

    public LocalDate getUploadDate() {
        return uploadDate;
    }

    
    public void setUploadDate(LocalDate uploadDate) {
        this.uploadDate = uploadDate;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }
}
