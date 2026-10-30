package com.nic.service;

import com.nic.model.MarriageDocumentAttached;
import com.nic.model.MarriageDocumentId;
import com.nic.repository.MarriageDocumentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class MarriageDocumentService {

    private final MarriageDocumentRepository documentRepository;

    public MarriageDocumentService(MarriageDocumentRepository documentRepository) {
        this.documentRepository = documentRepository;
    }

    public List<MarriageDocumentAttached> getDocumentsForApplicant(Integer compCd, LocalDate dateOfApplication) {
        return documentRepository.findByIdCompCdAndIdDateOfApplication(compCd, dateOfApplication);
    }

    @Transactional
    public void saveDocumentsForApplicant(Integer compCd, LocalDate dateOfApplication, List<String> documentCodes, String certificateCd, String samCentreCd) {
        // Clear existing attachments for updates
        documentRepository.deleteByIdCompCdAndIdDateOfApplication(compCd, dateOfApplication);

        // Save new attachments if any are provided
        if (documentCodes != null && !documentCodes.isEmpty()) {
            for (String docCode : documentCodes) {
                MarriageDocumentId docId = new MarriageDocumentId(compCd, dateOfApplication, docCode);
                MarriageDocumentAttached attachment = new MarriageDocumentAttached(docId, certificateCd, samCentreCd);
                documentRepository.save(attachment);
            }
        }
    }

    @Transactional
    public void deleteDocumentsForApplicant(Integer compCd, LocalDate dateOfApplication) {
        documentRepository.deleteByIdCompCdAndIdDateOfApplication(compCd, dateOfApplication);
    }
}