package com.nic.service;

import com.nic.model.MarriageDocumentMissing;
import com.nic.model.MarriageDocumentId;
import com.nic.repository.MarriageDocumentMissingRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class MarriageDocumentMissingService {

    private final MarriageDocumentMissingRepository documentMissingRepository;

    public MarriageDocumentMissingService(MarriageDocumentMissingRepository documentMissingRepository) {
        this.documentMissingRepository = documentMissingRepository;
    }

    public List<MarriageDocumentMissing> getDocumentsForApplicant(Integer compCd, LocalDate dateOfApplication) {
        return documentMissingRepository.findByIdCompCdAndIdDateOfApplication(compCd, dateOfApplication);
    }

    @Transactional
    public void saveDocumentsForApplicant(Integer compCd, LocalDate dateOfApplication, List<String> documentCodes, String certificateCd, String samCentreCd) {
        // Clear existing attachments for updates
        documentMissingRepository.deleteByIdCompCdAndIdDateOfApplication(compCd, dateOfApplication);

        // Save new attachments if any are provided
        if (documentCodes != null && !documentCodes.isEmpty()) {
            for (String docCode : documentCodes) {
                MarriageDocumentId docId = new MarriageDocumentId(compCd, dateOfApplication, docCode);
                MarriageDocumentMissing attachment = new MarriageDocumentMissing(docId, certificateCd, samCentreCd);
                documentMissingRepository.save(attachment);
            }
        }
    }

    @Transactional
    public void deleteDocumentsForApplicant(Integer compCd, LocalDate dateOfApplication) {
        documentMissingRepository.deleteByIdCompCdAndIdDateOfApplication(compCd, dateOfApplication);
    }
}