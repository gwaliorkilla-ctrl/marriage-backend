
package com.nic.controller;

import com.nic.dto.MarriageOfficerDto;
import com.nic.service.MarriageOfficerService;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/marriage-officers")
@RequiredArgsConstructor
public class MarriageOfficerController {

    private final MarriageOfficerService service;

    // CREATE OFFICER
    @PostMapping
    public ResponseEntity<MarriageOfficerDto> createOfficer(
            @RequestBody MarriageOfficerDto dto) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.createOfficer(dto));
    }

    // GET OFFICER BY CODE
    @GetMapping("/{officerCode}")
    public ResponseEntity<MarriageOfficerDto> getOfficer(
            @PathVariable String officerCode) {

        return ResponseEntity.ok(
                service.getOfficer(officerCode)
        );
    }

    // GET ALL / SEARCH OFFICERS
    @GetMapping
    public ResponseEntity<Page<MarriageOfficerDto>> getAllOfficers(

            @RequestParam(required = false) String officerName,

            @RequestParam(required = false) String currentYn,

            @RequestParam(required = false) String department,

            @PageableDefault(
                    page = 0,
                    size = 20,
                    sort = "officerName",
                    direction = Sort.Direction.ASC
            ) Pageable pageable) {

        return ResponseEntity.ok(
                service.getAllOfficers(
                        officerName,
                        currentYn,
                        department,
                        pageable
                )
        );
    }

    // UPDATE OFFICER
    @PutMapping("/{officerCode}")
    public ResponseEntity<MarriageOfficerDto> updateOfficer(
            @PathVariable String officerCode,
            @RequestBody MarriageOfficerDto dto) {

        return ResponseEntity.ok(
                service.updateOfficer(officerCode, dto)
        );
    }

    // DELETE OFFICER
    @DeleteMapping("/{officerCode}")
    public ResponseEntity<Void> deleteOfficer(
            @PathVariable String officerCode) {

        service.deleteOfficer(officerCode);

        return ResponseEntity.noContent().build();
    }
}
