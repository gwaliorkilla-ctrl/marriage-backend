package com.nic.service;

import com.nic.dto.MarriageApplicantRequest;
import com.nic.dto.MarriageApplicantResponse;
import com.nic.model.MarriageApplicant;
import com.nic.model.MarriageDocumentAttached;
import com.nic.repository.MarriageApplicantRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MarriageApplicantService {

    private final MarriageApplicantRepository repository;
    private final MarriageDocumentService documentService; // Injected for handling attachments

    // 1. ADD / CREATE (With Attached Documents)
    @Transactional
    public MarriageApplicant saveApplicantWithDocuments(MarriageApplicantRequest request) {
        MarriageApplicant applicant = request.getApplicant();
        
        if (applicant.getId().getCompCode() == null || applicant.getId().getCompCode().trim().isEmpty()) {
            String maxCompCode = repository.findMaxCompCodeByYear(applicant.getId().getDateOfApplication().getYear());
            applicant.getId().setCompCode(generateNextCompCode(maxCompCode));
        }

        // Save the main applicant
        MarriageApplicant savedApplicant = repository.save(applicant);

        // Save the attached documents
        String compCd = savedApplicant.getId().getCompCode();
        java.time.LocalDate appDate = savedApplicant.getId().getDateOfApplication();
        
        documentService.saveDocumentsForApplicant(
                compCd, 
                appDate, 
                request.getDocumentCodes(), 
                request.getCertificateCd(), 
                request.getSamCentreCd()
        );

        return savedApplicant;
    }

    private String generateNextCompCode(String maxCompCode) {
        if (maxCompCode == null || maxCompCode.trim().isEmpty()) {
            return "1";
        }
        try {
            long nextVal = Long.parseLong(maxCompCode.trim()) + 1;
            return String.valueOf(nextVal);
        } catch (NumberFormatException e) {
            return maxCompCode + "-1";
        }
    }

    // 2. READ / SEARCH
    public List<MarriageApplicant> getAllApplicants() {
        return repository.findAll();
    }

    public MarriageApplicantResponse getApplicantById(String applicantCode, String year) {
        MarriageApplicantResponse response = new MarriageApplicantResponse();
        response.setApplicant(repository.findByCompCodeAndYear(applicantCode, Integer.parseInt(year))
                .orElseThrow(() -> new RuntimeException("Applicant not found with code: " + applicantCode)));
        response.setDocumentCodes(documentService.getDocumentsForApplicant(applicantCode, response.getApplicant().getId().getDateOfApplication()));
        return response;
    }

    public List<MarriageApplicant> searchByName(String name) {
        return repository.findByGroomOrBrideName(name);
    }

    // 3. DELETE (Including attached documents)
    @Transactional
    public void deleteApplicant(String applicantCode, String year) {
        MarriageApplicantResponse response = getApplicantById(applicantCode, year);
        MarriageApplicant applicant = response.getApplicant();

        // Remove associated documents first to maintain integrity
        documentService.deleteDocumentsForApplicant(applicantCode, applicant.getId().getDateOfApplication());
        
        repository.deleteByCompCodeAndYear(applicantCode, Integer.parseInt(year));
    }

    // 4. FULL UPDATE (PUT)
    @Transactional
    public MarriageApplicant updateApplicant(String applicantCode, String year, MarriageApplicantRequest request) {
        MarriageApplicantResponse response = getApplicantById(applicantCode, year);
        MarriageApplicant applicant = response.getApplicant();

        BeanUtils.copyProperties(request.getApplicant(), applicant);
        MarriageApplicant updatedApplicant = repository.save(applicant);

        // Update documents if provided
        if (request.getDocumentCodes() != null) {
            documentService.saveDocumentsForApplicant(
                    applicantCode, 
                    applicant.getId().getDateOfApplication(), 
                    request.getDocumentCodes(), 
                    request.getCertificateCd(), 
                    request.getSamCentreCd()
            );
        }

        return updatedApplicant;
    }

    // 5. UPDATE SPECIFIC FIELD (PATCH) via Reflection
    @Transactional
    public MarriageApplicant updateSpecificField(String applicantCode, String year, Map<String, Object> fields) {
        MarriageApplicantResponse response = getApplicantById(applicantCode, year);
        MarriageApplicant applicant = response.getApplicant();

        fields.forEach((key, value) -> {
            Field field = ReflectionUtils.findField(MarriageApplicant.class, key);
            if (field != null) {
                field.setAccessible(true);
                ReflectionUtils.setField(field, applicant, value);
            }
        });

        return repository.save(applicant);
    }
}