package com.nic.service;

import com.nic.model.ApplicantArms;
import com.nic.model.ApplicantArmsId;
import com.nic.repository.ApplicantArmsRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class ApplicantArmsService {

    private final ApplicantArmsRepository repository;

    @Transactional
    public ApplicantArms saveApplicant(ApplicantArms applicant) {
        if (applicant.getId() == null) {
            applicant.setId(new ApplicantArmsId());
        }
        if (applicant.getId().getDateOfApplication() == null) {
            applicant.getId().setDateOfApplication(LocalDate.now());
        }
        if (applicant.getCertificateCode() == null) {
            applicant.setCertificateCode(1);
        }

        Integer maxCompCode = repository.findMaxCompCodeByYear(
                applicant.getId().getDateOfApplication().getYear()
        );
        applicant.getId().setCompCode(generateNextCompCode(maxCompCode));

        String currentUsername = SecurityContextHolder.getContext().getAuthentication() != null
                ? SecurityContextHolder.getContext().getAuthentication().getName()
                : "system";
        LocalDateTime now = LocalDateTime.now();
        applicant.setMuser(currentUsername);
        applicant.setMdate(now);
        applicant.setMtime(now);

        return repository.save(applicant);
    }

    private Integer generateNextCompCode(Integer maxCompCode) {
        if (maxCompCode == null) {
            return 1;
        }
        return maxCompCode + 1;
    }

    public List<ApplicantArms> getAllApplicants() {
        return repository.findAll();
    }

    public ApplicantArms getApplicantById(Integer applicantCode, String year) {
        return repository.findByCompCodeAndYear(applicantCode, Integer.parseInt(year))
                .orElseThrow(() -> new RuntimeException("Arms applicant not found with code: " + applicantCode));
    }

    public List<ApplicantArms> searchByName(String name) {
        return repository.findByApplicantOrFatherName(name);
    }

    public List<ApplicantArms> filterApplicants(
            Integer compCode,
            Integer year,
            LocalDate applicationDate,
            String name,
            String fatherName,
            String address,
            String fileNo) {
        return repository.filterApplicants(
                compCode,
                year,
                applicationDate,
                normalizeBlank(name),
                normalizeBlank(fatherName),
                normalizeBlank(address),
                normalizeBlank(fileNo)
        );
    }

    private String normalizeBlank(String value) {
        return (value == null || value.trim().isEmpty()) ? null : value.trim();
    }

    @Transactional
    public void deleteApplicant(Integer applicantCode, String year) {
        getApplicantById(applicantCode, year);
        repository.deleteByCompCodeAndYear(applicantCode, Integer.parseInt(year));
    }

    @Transactional
    public ApplicantArms updateApplicant(Integer applicantCode, String year, ApplicantArms applicantDetails) {
        ApplicantArms existing = getApplicantById(applicantCode, year);
        ApplicantArmsId preservedId = existing.getId();

        BeanUtils.copyProperties(applicantDetails, existing, "id");
        existing.setId(preservedId);

        String currentUsername = SecurityContextHolder.getContext().getAuthentication() != null
                ? SecurityContextHolder.getContext().getAuthentication().getName()
                : existing.getMuser();
        LocalDateTime now = LocalDateTime.now();
        existing.setMuser(currentUsername);
        existing.setMdate(now);
        existing.setMtime(now);

        return repository.save(existing);
    }

    @Transactional
    public ApplicantArms updateSpecificField(Integer applicantCode, String year, Map<String, Object> fields) {
        ApplicantArms existing = getApplicantById(applicantCode, year);

        fields.forEach((key, value) -> {
            Field field = ReflectionUtils.findField(ApplicantArms.class, key);
            if (field != null && !"id".equals(key)) {
                field.setAccessible(true);
                ReflectionUtils.setField(field, existing, value);
            }
        });

        LocalDateTime now = LocalDateTime.now();
        existing.setMdate(now);
        existing.setMtime(now);

        return repository.save(existing);
    }
}