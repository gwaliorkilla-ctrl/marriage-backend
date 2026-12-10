package com.nic.controller;

import com.nic.model.MTehsil;
import com.nic.service.TehsilService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tehsils")
public class TehsilController {

    @Autowired
    private TehsilService tehsilService;

    @GetMapping
    public List<MTehsil> getAllTehsils() {
        return tehsilService.getAllTehsils();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MTehsil> getTehsilById(@PathVariable("id") Integer tehsilCode) {
        return tehsilService.getTehsilById(tehsilCode)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/district/{districtCode}")
    public List<MTehsil> getTehsilsByDistrict(@PathVariable("districtCode") Integer districtCode) {
        return tehsilService.getTehsilsByDistrict(districtCode);
    }

    @GetMapping("/state/{stateCode}")
    public List<MTehsil> getTehsilsByState(@PathVariable("stateCode") Integer stateCode) {
        return tehsilService.getTehsilsByState(stateCode);
    }

    @PostMapping
    public MTehsil createTehsil(@RequestBody MTehsil tehsil) {
        return tehsilService.saveTehsil(tehsil);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MTehsil> updateTehsil(
            @PathVariable("id") Integer tehsilCode,
            @RequestBody MTehsil tehsilDetails) {
        try {
            MTehsil updatedTehsil = tehsilService.updateTehsil(tehsilCode, tehsilDetails);
            return ResponseEntity.ok(updatedTehsil);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTehsil(@PathVariable("id") Integer tehsilCode) {
        try {
            tehsilService.deleteTehsil(tehsilCode);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}