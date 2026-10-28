package com.nic.dto;

import com.nic.model.MarriageApplicant;
import lombok.Data;
import java.util.List;

@Data
public class MarriageApplicantRequest {
    private MarriageApplicant applicant;
    private List<String> documentCodes;
    private String certificateCd;
    private String samCentreCd;
}