package com.nic.service;

import com.nic.dto.MarriageApplicantRequest;
import com.nic.dto.MarriageApplicantResponse;
import com.nic.model.BrideInfo;
import com.nic.model.GroomInfo;
import com.nic.model.MarriageApplicant;
import com.nic.repository.MarriageApplicantRepository;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MarriageApplicantService {

    private final MarriageApplicantRepository repository;
    private final MarriageDocumentService documentService; // Injected for handling attachments
    private final MarriageDocumentMissingService documentMissingService;

    // 1. ADD / CREATE (With Attached Documents)
    @Transactional
    public MarriageApplicant saveApplicantWithDocuments(MarriageApplicantRequest request) {
        MarriageApplicant applicant = request.getApplicant();
        Integer maxCompCode = repository.findMaxCompCodeByYear(applicant.getId().getDateOfApplication().getYear());
        applicant.getId().setCompCode(generateNextCompCode(maxCompCode));
        String currentUsername = SecurityContextHolder.getContext().getAuthentication().getName();
        applicant.setMuser(currentUsername);
        applicant.setMdate(LocalDate.now());
        applicant.setMtime(LocalTime.now());
        BrideInfo bride = applicant.getBride();
        bride.setStatus("1");
        bride.setSdoRepDt(LocalDate.now());
        applicant.setBride(bride);

        GroomInfo groom = applicant.getGroom();
        groom.setStatus(1);
        groom.setSdoRepDt(LocalDate.now());
        // Save the main applicant
        MarriageApplicant savedApplicant = repository.save(applicant);

        // Save the attached documents
        Integer compCd = savedApplicant.getId().getCompCode();
        java.time.LocalDate appDate = savedApplicant.getId().getDateOfApplication();
        
        documentService.saveDocumentsForApplicant(
                compCd, 
                appDate, 
                request.getDocumentCodes(), 
                request.getCertificateCd(), 
                request.getSamCentreCd()
        );
        documentMissingService.saveDocumentsForApplicant(
                compCd, 
                appDate, 
                request.getMissingDocumentCodes(), 
                request.getCertificateCd(), 
                request.getSamCentreCd()
        );
        return savedApplicant;
    }

    private Integer generateNextCompCode(Integer maxCompCode) {
        if (maxCompCode == null || maxCompCode.toString().trim().isEmpty()) {
            return 1;
        }
        try {
            long nextVal = Long.parseLong(maxCompCode.toString().trim()) + 1;
            return Math.toIntExact(nextVal);
        } catch (NumberFormatException e) {
            return Integer.parseInt(maxCompCode.toString().trim()) + 1;
        }
    }

    // 2. READ / SEARCH
    public List<MarriageApplicant> getAllApplicants() {
        return repository.findAll();
    }

    public MarriageApplicantResponse getApplicantById(Integer applicantCode, String year) {
        MarriageApplicantResponse response = new MarriageApplicantResponse();
        response.setApplicant(repository.findByCompCodeAndYear(applicantCode, Integer.parseInt(year))
                .orElseThrow(() -> new RuntimeException("Applicant not found with code: " + applicantCode)));
        response.setDocumentCodes(documentService.getDocumentsForApplicant(applicantCode, response.getApplicant().getId().getDateOfApplication()));
        response.setMissingDocumentCodes(documentMissingService.getDocumentsForApplicant(applicantCode, response.getApplicant().getId().getDateOfApplication()));
        return response;
    }

    public List<MarriageApplicant> searchByName(String name) {
        return repository.findByGroomOrBrideName(name);
    }

    // 3. DELETE (Including attached documents)
    @Transactional
    public void deleteApplicant(Integer applicantCode, String year) {
        MarriageApplicantResponse response = getApplicantById(applicantCode, year);
        MarriageApplicant applicant = response.getApplicant();

        // Remove associated documents first to maintain integrity
        documentService.deleteDocumentsForApplicant(applicantCode, applicant.getId().getDateOfApplication());
        documentMissingService.deleteDocumentsForApplicant(applicantCode, applicant.getId().getDateOfApplication());
        repository.deleteByCompCodeAndYear(applicantCode, Integer.parseInt(year));
    }

    // 4. FULL UPDATE (PUT)
    @Transactional
    public MarriageApplicant updateApplicant(Integer applicantCode, String year, MarriageApplicantRequest request) {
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
        if (request.getMissingDocumentCodes() != null) {
            documentMissingService.saveDocumentsForApplicant(
                    applicantCode, 
                    applicant.getId().getDateOfApplication(), 
                    request.getMissingDocumentCodes(), 
                    request.getCertificateCd(), 
                    request.getSamCentreCd()
            );
        }
        return updatedApplicant;
    }

    // 5. UPDATE SPECIFIC FIELD (PATCH) via Reflection
    @Transactional
    public MarriageApplicant updateSpecificField(Integer applicantCode, String year, Map<String, Object> fields) {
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