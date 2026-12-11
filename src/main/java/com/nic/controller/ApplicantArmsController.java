package com.nic.controller;

import com.nic.model.ApplicantArms;
import com.nic.service.ApplicantArmsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/arms-applicants")
@RequiredArgsConstructor
public class ApplicantArmsController {

    private final ApplicantArmsService service;

    @PostMapping
    public ResponseEntity<ApplicantArms> addApplicant(@RequestBody ApplicantArms applicant) {
        ApplicantArms created = service.saveApplicant(applicant);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public List<ApplicantArms> getAllApplicants() {
        return service.getAllApplicants();
    }

    @GetMapping("/{applicantCode}")
    public ResponseEntity<ApplicantArms> getByApplicantCode(
            @PathVariable Integer applicantCode,
            @RequestParam String year) {
        return ResponseEntity.ok(service.getApplicantById(applicantCode, year));
    }

    @GetMapping("/search")
    public List<ApplicantArms> searchByName(@RequestParam String name) {
        return service.searchByName(name);
    }

    @GetMapping("/filter")
    public List<ApplicantArms> filterApplicants(
            @RequestParam(required = false) Integer compCode,
            @RequestParam(required = false) Integer year,
            @RequestParam(required = false) LocalDate applicationDate,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String fatherName,
            @RequestParam(required = false) String address,
            @RequestParam(required = false) String fileNo) {
        return service.filterApplicants(compCode, year, applicationDate, name, fatherName, address, fileNo);
    }

    @PutMapping("/{applicantCode}")
    public ResponseEntity<ApplicantArms> updateApplicant(
            @PathVariable Integer applicantCode,
            @RequestParam String year,
            @RequestBody ApplicantArms applicantDetails) {
        return ResponseEntity.ok(service.updateApplicant(applicantCode, year, applicantDetails));
    }

    @PatchMapping("/{applicantCode}")
    public ResponseEntity<ApplicantArms> updateSpecificField(
            @PathVariable Integer applicantCode,
            @RequestParam String year,
            @RequestBody Map<String, Object> fields) {
        return ResponseEntity.ok(service.updateSpecificField(applicantCode, year, fields));
    }

    @DeleteMapping("/{applicantCode}")
    public ResponseEntity<Void> deleteApplicant(
            @PathVariable Integer applicantCode,
            @RequestParam String year) {
        service.deleteApplicant(applicantCode, year);
        return ResponseEntity.noContent().build();
    }
}