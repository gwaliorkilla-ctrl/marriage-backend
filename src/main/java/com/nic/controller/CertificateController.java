package com.nic.controller;

import com.nic.model.CertificateMaster;
import com.nic.service.CertificateService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/certificates")
public class CertificateController {

    private final CertificateService service;

    public CertificateController(CertificateService service) {
        this.service = service;
    }

    // GET: Get all certificates
    @GetMapping
    public ResponseEntity<List<CertificateMaster>> getAllCertificates() {
        return ResponseEntity.ok(service.getAllCertificates());
    }

    // GET: Get single certificate by code
    @GetMapping("/{certificateCode}")
    public ResponseEntity<CertificateMaster> getCertificateByCode(@PathVariable String certificateCode) {
        return service.getCertificateByCode(certificateCode)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // POST: Create a new certificate master record
    @PostMapping
    public ResponseEntity<CertificateMaster> createCertificate(@RequestBody CertificateMaster certificate) {
        CertificateMaster created = service.createCertificate(certificate);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // PUT: Update an existing certificate master record
    @PutMapping("/{certificateCode}")
    public ResponseEntity<CertificateMaster> updateCertificate(
            @PathVariable String certificateCode,
            @RequestBody CertificateMaster updatedDetails) {
        
        return service.updateCertificate(certificateCode, updatedDetails)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    // DELETE: Delete a certificate record
    @DeleteMapping("/{certificateCode}")
    public ResponseEntity<Void> deleteCertificate(@PathVariable String certificateCode) {
        boolean deleted = service.deleteCertificate(certificateCode);
        
        if (deleted) {
            return ResponseEntity.noContent().build();
        }
        
        return ResponseEntity.notFound().build();
    }
}