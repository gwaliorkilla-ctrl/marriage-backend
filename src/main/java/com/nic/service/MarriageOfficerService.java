
package com.nic.service;

import com.nic.dto.MarriageOfficerDto;
import com.nic.model.MarriageOfficer;
import com.nic.repository.MarriageOfficerRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.Objects;

@Service
@RequiredArgsConstructor
@Transactional
public class MarriageOfficerService {

    private final MarriageOfficerRepository repository;

    // CREATE
    public MarriageOfficerDto createOfficer(MarriageOfficerDto dto) {

        if (repository.existsById(dto.getOfficerCode())) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Officer code already exists"
            );
        }

        validateDates(dto);

        MarriageOfficer officer = new MarriageOfficer();
        copyToEntity(dto, officer);

        return convertToDto(repository.save(officer));
    }

    // GET BY ID
    @Transactional(readOnly = true)
    public MarriageOfficerDto getOfficer(String officerCode) {

        MarriageOfficer officer = repository.findById(officerCode)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Officer not found: " + officerCode
                ));

        return convertToDto(officer);
    }

    // GET ALL / SEARCH WITH PAGINATION
    @Transactional(readOnly = true)
    public Page<MarriageOfficerDto> getAllOfficers(
            String officerName,
            String currentYn,
            String department,
            Pageable pageable) {

        return repository.searchOfficers(
                officerName,
                currentYn,
                department,
                pageable
        ).map(this::convertToDto);
    }

    // UPDATE
    public MarriageOfficerDto updateOfficer(
            String officerCode,
            MarriageOfficerDto dto) {

        MarriageOfficer officer = repository.findById(officerCode)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Officer not found: " + officerCode
                ));

        if (!Objects.equals(officerCode, dto.getOfficerCode())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Officer code cannot be changed"
            );
        }

        validateDates(dto);
        copyToEntity(dto, officer);

        return convertToDto(repository.save(officer));
    }

    // DELETE
    public void deleteOfficer(String officerCode) {

        MarriageOfficer officer = repository.findById(officerCode)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Officer not found: " + officerCode
                ));

        repository.delete(officer);
    }

    // DATE VALIDATION
    private void validateDates(MarriageOfficerDto dto) {

        if (dto.getFromDate() != null &&
                dto.getToDate() != null &&
                dto.getFromDate().isAfter(dto.getToDate())) {

            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "From date cannot be after to date"
            );
        }
    }

    // ENTITY TO DTO
    private MarriageOfficerDto convertToDto(MarriageOfficer officer) {

        MarriageOfficerDto dto = new MarriageOfficerDto();

        dto.setOfficerCode(officer.getOfficerCode());
        dto.setOfficerName(officer.getOfficerName());
        dto.setDesigCode(officer.getDesigCode());
        dto.setCurrentYn(officer.getCurrentYn());
        dto.setMdate(officer.getMdate());
        dto.setMtime(officer.getMtime());
        dto.setMuser(officer.getMuser());
        dto.setDepartment(officer.getDepartment());
        dto.setSamCentreCd(officer.getSamCentreCd());
        dto.setPriority(officer.getPriority());
        dto.setFromDate(officer.getFromDate());
        dto.setToDate(officer.getToDate());
        dto.setAppRecvd(officer.getAppRecvd());
        dto.setAppDisposed(officer.getAppDisposed());
        dto.setAppRejected(officer.getAppRejected());
        dto.setPendingDueDateCross(officer.getPendingDueDateCross());
        dto.setPendingDueDateNotCross(officer.getPendingDueDateNotCross());

        return dto;
    }

    // DTO TO ENTITY
    private void copyToEntity(
            MarriageOfficerDto dto,
            MarriageOfficer officer) {

        officer.setOfficerCode(dto.getOfficerCode());
        officer.setOfficerName(dto.getOfficerName());
        officer.setDesigCode(dto.getDesigCode());
        officer.setCurrentYn(dto.getCurrentYn());
        officer.setMdate(dto.getMdate());
        officer.setMtime(dto.getMtime());
        officer.setMuser(dto.getMuser());
        officer.setDepartment(dto.getDepartment());
        officer.setSamCentreCd(dto.getSamCentreCd());
        officer.setPriority(dto.getPriority());
        officer.setFromDate(dto.getFromDate());
        officer.setToDate(dto.getToDate());
        officer.setAppRecvd(dto.getAppRecvd());
        officer.setAppDisposed(dto.getAppDisposed());
        officer.setAppRejected(dto.getAppRejected());
        officer.setPendingDueDateCross(dto.getPendingDueDateCross());
        officer.setPendingDueDateNotCross(dto.getPendingDueDateNotCross());
    }
}
