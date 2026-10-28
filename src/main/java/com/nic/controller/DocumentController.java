package com.nic.controller;

import com.nic.model.DocumentMaster;
import com.nic.service.DocumentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentService service;

    public DocumentController(DocumentService service) {
        this.service = service;
    }

    // GET: Get all documents
    @GetMapping
    public ResponseEntity<List<DocumentMaster>> getAllDocuments() {
        return ResponseEntity.ok(service.getAllDocuments());
    }

    // GET: Get single document by code
    @GetMapping("/{documentCode}")
    public ResponseEntity<DocumentMaster> getDocumentByCode(@PathVariable String documentCode) {
        return service.getDocumentByCode(documentCode)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST: Create a new document master record
    @PostMapping
    public ResponseEntity<DocumentMaster> createDocument(@RequestBody DocumentMaster document) {
        DocumentMaster created = service.createDocument(document);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // PUT: Update an existing document master record
    @PutMapping("/{documentCode}")
    public ResponseEntity<DocumentMaster> updateDocument(
            @PathVariable String documentCode,
            @RequestBody DocumentMaster updatedDetails) {
        
        return service.updateDocument(documentCode, updatedDetails)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE: Delete a document record
    @DeleteMapping("/{documentCode}")
    public ResponseEntity<Void> deleteDocument(@PathVariable String documentCode) {
        boolean deleted = service.deleteDocument(documentCode);
        
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.notFound().build();
    }
}