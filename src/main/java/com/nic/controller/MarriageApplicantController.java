package com.nic.controller;

import com.nic.dto.MarriageApplicantRequest;
import com.nic.dto.MarriageApplicantResponse;
import com.nic.model.MarriageApplicant;
import com.nic.service.MarriageApplicantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/marriage-applicants")
@RequiredArgsConstructor
public class MarriageApplicantController {

    private final MarriageApplicantService service;

    // 1. ADD (POST) - Uses DTO to handle applicant + documents attached together
    @PostMapping
    public ResponseEntity<MarriageApplicant> addApplicant(@RequestBody MarriageApplicantRequest request) {
        MarriageApplicant created = service.saveApplicantWithDocuments(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // 2. SEARCH / READ (GET all, by ID, or by Name)
    @GetMapping
    public List<MarriageApplicant> getAllApplicants() {
        return service.getAllApplicants();
    }

    @GetMapping("/{applicantCode}")
    public ResponseEntity<MarriageApplicantResponse> getByApplicantCode(
            @PathVariable Integer applicantCode, 
            @RequestParam String year) {
        return ResponseEntity.ok(service.getApplicantById(applicantCode, year));
    }

    @GetMapping("/search")
    public List<MarriageApplicant> searchByName(@RequestParam String name) {
        return service.searchByName(name);
    }

    // 3. FULL UPDATE (PUT) - Uses DTO to update applicant + attached documents
    @PutMapping("/{applicantCode}")
    public ResponseEntity<MarriageApplicant> updateApplicant(
            @PathVariable Integer applicantCode, 
            @RequestParam String year,
            @RequestBody MarriageApplicantRequest request) {
        return ResponseEntity.ok(service.updateApplicant(applicantCode, year, request));
    }

    // 4. UPDATE SPECIFIC FIELD (PATCH)
    @PatchMapping("/{applicantCode}")
    public ResponseEntity<MarriageApplicant> updateSpecificField(
            @PathVariable Integer applicantCode, 
            @RequestParam String year,
            @RequestBody Map<String, Object> fields) {
        return ResponseEntity.ok(service.updateSpecificField(applicantCode, year, fields));
    }

    // 5. DELETE (DELETE)
    @DeleteMapping("/{applicantCode}")
    public ResponseEntity<Void> deleteApplicant(
            @PathVariable Integer applicantCode, 
            @RequestParam String year) {
        service.deleteApplicant(applicantCode, year);
        return ResponseEntity.noContent().build();
    }
}