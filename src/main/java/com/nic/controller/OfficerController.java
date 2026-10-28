package com.nic.controller;

import com.nic.model.MOfficer;
import com.nic.service.OfficerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/officers")
public class OfficerController {

    @Autowired
    private OfficerService officerService;

    @GetMapping
    public List<MOfficer> getAllOfficers() {
        return officerService.getAllOfficers();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MOfficer> getOfficerById(@PathVariable("id") String officerCode) {
        return officerService.getOfficerById(officerCode)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/department/{dept}")
    public List<MOfficer> getOfficersByDepartment(@PathVariable("dept") String department) {
        return officerService.getOfficersByDepartment(department);
    }

    @PostMapping
    public MOfficer createOfficer(@RequestBody MOfficer officer) {
        return officerService.saveOfficer(officer);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MOfficer> updateOfficer(
            @PathVariable("id") String officerCode, 
            @RequestBody MOfficer officerDetails) {
        try {
            MOfficer updatedOfficer = officerService.updateOfficer(officerCode, officerDetails);
            return ResponseEntity.ok(updatedOfficer);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOfficer(@PathVariable("id") String officerCode) {
        try {
            officerService.deleteOfficer(officerCode);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}