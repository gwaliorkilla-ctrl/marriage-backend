package com.nic.controller;

import com.nic.model.MPoliceStation;
import com.nic.service.PoliceStationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/police-stations")
public class PoliceStationController {

    @Autowired
    private PoliceStationService policeStationService;

    @GetMapping
    public List<MPoliceStation> getAllPoliceStations() {
        return policeStationService.getAllPoliceStations();
    }

    @GetMapping("/{id}")
    public ResponseEntity<MPoliceStation> getPoliceStationById(@PathVariable("id") Integer psCode) {
        return policeStationService.getPoliceStationById(psCode)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/district/{distcd}")
    public List<MPoliceStation> getPoliceStationsByDistrict(@PathVariable("distcd") String distcd) {
        return policeStationService.getPoliceStationsByDistrict(distcd);
    }

    @GetMapping("/state/{statecd}")
    public List<MPoliceStation> getPoliceStationsByState(@PathVariable("statecd") String statecd) {
        return policeStationService.getPoliceStationsByState(statecd);
    }

    @PostMapping
    public MPoliceStation createPoliceStation(@RequestBody MPoliceStation policeStation) {
        return policeStationService.savePoliceStation(policeStation);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MPoliceStation> updatePoliceStation(
            @PathVariable("id") Integer psCode,
            @RequestBody MPoliceStation details) {
        try {
            MPoliceStation updated = policeStationService.updatePoliceStation(psCode, details);
            return ResponseEntity.ok(updated);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePoliceStation(@PathVariable("id") Integer psCode) {
        try {
            policeStationService.deletePoliceStation(psCode);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}