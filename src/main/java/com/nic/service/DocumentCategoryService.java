package com.nic.service;

import com.nic.model.DocumentCategory;
import com.nic.model.DocumentCategoryId;
import com.nic.repository.DocumentCategoryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class DocumentCategoryService {

    private final DocumentCategoryRepository repository;

    public DocumentCategoryService(DocumentCategoryRepository repository) {
        this.repository = repository;
    }

    public List<DocumentCategory> getDocumentsByCertificateCode(String certificateCode) {
        return repository.findByIdCertificateCode(certificateCode);
    }

    // CREATE
    public DocumentCategory createDocumentCategory(DocumentCategory documentCategory) {
        // Optional: set audit timestamps/users on create
        documentCategory.setMdate(LocalDate.now());
        documentCategory.setMtime(LocalTime.now());
        return repository.save(documentCategory);
    }

    // UPDATE
    public Optional<DocumentCategory> updateDocumentCategory(String certificateCode, String documentCode, DocumentCategory updatedDetails) {
        DocumentCategoryId id = new DocumentCategoryId(certificateCode, documentCode);
        
        return repository.findById(id).map(existingDoc -> {
            existingDoc.setDocumentCategoryCode(updatedDetails.getDocumentCategoryCode());
            existingDoc.setDocumentCategoryDesc(updatedDetails.getDocumentCategoryDesc());
            existingDoc.setPriority(updatedDetails.getPriority());
            existingDoc.setPrintPointNo(updatedDetails.getPrintPointNo());
            existingDoc.setMdate(LocalDate.now());
            existingDoc.setMtime(LocalTime.now());
            existingDoc.setMuser(updatedDetails.getMuser());
            
            return repository.save(existingDoc);
        });
    }

    // DELETE
    public boolean deleteDocumentCategory(String certificateCode, String documentCode) {
        DocumentCategoryId id = new DocumentCategoryId(certificateCode, documentCode);
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}