package com.nic.controller;

import com.nic.model.MVillage;
import com.nic.service.VillageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/villages")
public class VillageController {

    @Autowired
    private VillageService villageService;

    @GetMapping
    public List<MVillage> getAllVillages() {
        return villageService.getAllVillages();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MVillage> getVillageById(@PathVariable("id") Integer villageCode) {
        return villageService.getVillageById(villageCode)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/tehsil/{tehsilCode}")
    public List<MVillage> getVillagesByTehsil(@PathVariable("tehsilCode") Integer tehsilCode) {
        return villageService.getVillagesByTehsil(tehsilCode);
    }

    @PostMapping
    public MVillage createVillage(@RequestBody MVillage village) {
        return villageService.saveVillage(village);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MVillage> updateVillage(
            @PathVariable("id") Integer villageCode,
            @RequestBody MVillage villageDetails) {
        try {
            MVillage updatedVillage = villageService.updateVillage(villageCode, villageDetails);
            return ResponseEntity.ok(updatedVillage);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVillage(@PathVariable("id") Integer villageCode) {
        try {
            villageService.deleteVillage(villageCode);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}