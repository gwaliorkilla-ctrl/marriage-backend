package com.nic.repository;

import com.nic.model.MarriageDocumentMissing;
import com.nic.model.MarriageDocumentId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface MarriageDocumentMissingRepository extends JpaRepository<MarriageDocumentMissing, MarriageDocumentId> {

    // Find all documents attached to a specific application
    List<MarriageDocumentMissing> findByIdCompCdAndIdDateOfApplication(Integer compCd, LocalDate dateOfApplication);

    // Delete documents when an application is updated/replaced
    void deleteByIdCompCdAndIdDateOfApplication(Integer compCd, LocalDate dateOfApplication);
}