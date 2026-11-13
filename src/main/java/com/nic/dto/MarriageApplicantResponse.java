package com.nic.dto;

import com.nic.model.MarriageApplicant;
import com.nic.model.MarriageDocumentAttached;
import com.nic.model.MarriageDocumentMissing;

import lombok.Data;
import java.util.List;

@Data
public class MarriageApplicantResponse {
    private MarriageApplicant applicant;
    private List<MarriageDocumentAttached> documentCodes;
    private List<MarriageDocumentMissing> missingDocumentCodes;
}