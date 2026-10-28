package com.nic.service;

import com.nic.model.CertificateMaster;
import com.nic.repository.CertificateRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class CertificateService {

    private final CertificateRepository repository;

    public CertificateService(CertificateRepository repository) {
        this.repository = repository;
    }

    // GET ALL
    public List<CertificateMaster> getAllCertificates() {
        return repository.findAll();
    }

    // GET BY CODE
    public Optional<CertificateMaster> getCertificateByCode(String certificateCode) {
        return repository.findById(certificateCode);
    }

    // CREATE
    public CertificateMaster createCertificate(CertificateMaster certificate) {
        certificate.setMdate(LocalDate.now());
        certificate.setMtime(LocalTime.now());
        return repository.save(certificate);
    }

    // UPDATE
    public Optional<CertificateMaster> updateCertificate(String certificateCode, CertificateMaster updatedDetails) {
        return repository.findById(certificateCode).map(existingCert -> {
            existingCert.setCertificateDesc(updatedDetails.getCertificateDesc());
            existingCert.setCertificateDescE(updatedDetails.getCertificateDescE());
            existingCert.setDisposalDays(updatedDetails.getDisposalDays());
            existingCert.setDepttServiceCharge(updatedDetails.getDepttServiceCharge());
            existingCert.setOutputDocument(updatedDetails.getOutputDocument());
            existingCert.setFromDate(updatedDetails.getFromDate());
            existingCert.setToDate(updatedDetails.getToDate());
            existingCert.setAppRecvd(updatedDetails.getAppRecvd());
            existingCert.setAppDisposed(updatedDetails.getAppDisposed());
            existingCert.setAppRejected(updatedDetails.getAppRejected());
            existingCert.setPendingDueDateCross(updatedDetails.getPendingDueDateCross());
            existingCert.setPendingDueDateNotCross(updatedDetails.getPendingDueDateNotCross());
            existingCert.setNoApplSold(updatedDetails.getNoApplSold());
            existingCert.setMdate(LocalDate.now());
            existingCert.setMtime(LocalTime.now());
            existingCert.setMuser(updatedDetails.getMuser());
            
            return repository.save(existingCert);
        });
    }

    // DELETE
    public boolean deleteCertificate(String certificateCode) {
        if (repository.existsById(certificateCode)) {
            repository.deleteById(certificateCode);
            return true;
        }
        return false;
    }
}