package com.nic.service;

import com.nic.model.DocumentMaster;
import com.nic.repository.DocumentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class DocumentService {

    private final DocumentRepository repository;

    public DocumentService(DocumentRepository repository) {
        this.repository = repository;
    }

    // GET ALL
    public List<DocumentMaster> getAllDocuments() {
        return repository.findAll();
    }

    // GET BY CODE
    public Optional<DocumentMaster> getDocumentByCode(String documentCode) {
        return repository.findById(documentCode);
    }

    // CREATE
    public DocumentMaster createDocument(DocumentMaster document) {
        document.setMdate(LocalDate.now());
        document.setMtime(LocalTime.now());
        return repository.save(document);
    }

    // UPDATE
    public Optional<DocumentMaster> updateDocument(String documentCode, DocumentMaster updatedDetails) {
        return repository.findById(documentCode).map(existingDoc -> {
            existingDoc.setDocumentDesc(updatedDetails.getDocumentDesc());
            existingDoc.setMdate(LocalDate.now());
            existingDoc.setMtime(LocalTime.now());
            existingDoc.setMuser(updatedDetails.getMuser());
            
            return repository.save(existingDoc);
        });
    }

    // DELETE
    public boolean deleteDocument(String documentCode) {
        if (repository.existsById(documentCode)) {
            repository.deleteById(documentCode);
            return true;
        }
        return false;
    }
}