package com.nic.controller;

import com.nic.model.SubDivision;
import com.nic.service.SubDivisionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/subdivisions")
public class SubDivisionController {

    @Autowired
    private SubDivisionService subdivisionService;

    @GetMapping
    public ResponseEntity<List<SubDivision>> getAllSubdivisions() {
        List<SubDivision> subdivisions = subdivisionService.getAllSubdivisions();
        return ResponseEntity.ok(subdivisions);
    }

    @GetMapping("/{code}")
    public ResponseEntity<SubDivision> getSubdivisionByCode(@PathVariable("code") Integer subdivisionCd) {
        Optional<SubDivision> subdivision = subdivisionService.getSubdivisionByCode(subdivisionCd);
        return subdivision.map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<SubDivision> createSubdivision(@RequestBody SubDivision subdivision) {
        SubDivision savedSubdivision = subdivisionService.saveSubdivision(subdivision);
        return ResponseEntity.ok(savedSubdivision);
    }

    @PutMapping("/{code}")
    public ResponseEntity<SubDivision> updateSubdivision(
            @PathVariable("code") Integer subdivisionCd, 
            @RequestBody SubDivision subdivisionDetails) {
        SubDivision updatedSubdivision = subdivisionService.updateSubdivision(subdivisionCd, subdivisionDetails);
        if (updatedSubdivision != null) {
            return ResponseEntity.ok(updatedSubdivision);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<Void> deleteSubdivision(@PathVariable("code") Integer subdivisionCd) {
        boolean deleted = subdivisionService.deleteSubdivision(subdivisionCd);
        if (deleted) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}