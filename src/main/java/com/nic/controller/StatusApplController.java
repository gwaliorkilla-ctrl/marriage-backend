package com.nic.controller;

import com.nic.model.StatusAppl;
import com.nic.service.StatusApplService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/status-appl")
public class StatusApplController {

    @Autowired
    private StatusApplService service;

    @GetMapping
    public List<StatusAppl> getAllStatuses() {
        return service.getAllStatuses();
    }

    @GetMapping("/{id}")
    public ResponseEntity<StatusAppl> getStatusById(@PathVariable Integer id) {
        return service.getStatusById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public StatusAppl createStatus(@RequestBody StatusAppl statusAppl) {
        return service.saveStatus(statusAppl);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StatusAppl> updateStatus(@PathVariable Integer id, @RequestBody StatusAppl statusDetails) {
        try {
            StatusAppl updatedStatus = service.updateStatus(id, statusDetails);
            return ResponseEntity.ok(updatedStatus);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStatus(@PathVariable Integer id) {
        service.deleteStatus(id);
        return ResponseEntity.noContent().build();
    }
}