package com.nic.controller;

import com.nic.model.DocumentCategory;
import com.nic.service.DocumentCategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/document-categories")
public class DocumentCategoryController {

    private final DocumentCategoryService service;

    public DocumentCategoryController(DocumentCategoryService service) {
        this.service = service;
    }

    // GET: Find by Certificate Code
    @GetMapping("/certificate/{certificateCode}")
    public ResponseEntity<List<DocumentCategory>> getDocumentsByCertificate(
            @PathVariable String certificateCode) {
        
        List<DocumentCategory> documents = service.getDocumentsByCertificateCode(certificateCode);
        
        if (documents.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        return ResponseEntity.ok(documents);
    }

    // POST: Create a new document category mapping
    @PostMapping
    public ResponseEntity<DocumentCategory> createDocumentCategory(@RequestBody DocumentCategory documentCategory) {
        DocumentCategory created = service.createDocumentCategory(documentCategory);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // PUT: Update an existing record using composite keys as path variables
    @PutMapping("/{certificateCode}/{documentCode}")
    public ResponseEntity<DocumentCategory> updateDocumentCategory(
            @PathVariable String certificateCode,
            @PathVariable String documentCode,
            @RequestBody DocumentCategory updatedDetails) {
        
        return service.updateDocumentCategory(certificateCode, documentCode, updatedDetails)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE: Delete a record using composite keys as path variables
    @DeleteMapping("/{certificateCode}/{documentCode}")
    public ResponseEntity<Void> deleteDocumentCategory(
            @PathVariable String certificateCode,
            @PathVariable String documentCode) {
        
        boolean deleted = service.deleteDocumentCategory(certificateCode, documentCode);
        
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.notFound().build();
    }
}