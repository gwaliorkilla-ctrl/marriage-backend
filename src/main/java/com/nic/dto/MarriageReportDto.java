package com.nic.dto;

import java.util.Date;
import java.util.List;

public class MarriageReportDto {
    private String compCode;
    private Date dateOfApplication;
    private String samCentreCd;
    private String certificateCode;
    private String groomName;
    private String groomFname;
    private String brideName;
    private String brideFname;
    private Date dueDate;
    private String officerName;
    private List<DocumentDto> attachedDocuments;

    // Default Constructor
    public MarriageReportDto() {}

    // Getters and Setters
    public String getCompCode() {
        return compCode;
    }

    public void setCompCode(String compCode) {
        this.compCode = compCode;
    }

    public Date getDateOfApplication() {
        return dateOfApplication;
    }

    public void setDateOfApplication(Date dateOfApplication) {
        this.dateOfApplication = dateOfApplication;
    }

    public String getSamCentreCd() {
        return samCentreCd;
    }

    public void setSamCentreCd(String samCentreCd) {
        this.samCentreCd = samCentreCd;
    }

    public String getCertificateCode() {
        return certificateCode;
    }

    public void setCertificateCode(String certificateCode) {
        this.certificateCode = certificateCode;
    }

    public String getGroomName() {
        return groomName;
    }

    public void setGroomName(String groomName) {
        this.groomName = groomName;
    }

    public String getGroomFname() {
        return groomFname;
    }

    public void setGroomFname(String groomFname) {
        this.groomFname = groomFname;
    }

    public String getBrideName() {
        return brideName;
    }

    public void setBrideName(String brideName) {
        this.brideName = brideName;
    }

    public String getBrideFname() {
        return brideFname;
    }

    public void setBrideFname(String brideFname) {
        this.brideFname = brideFname;
    }

    public Date getDueDate() {
        return dueDate;
    }

    public void setDueDate(Date dueDate) {
        this.dueDate = dueDate;
    }

    public String getOfficerName() {
        return officerName;
    }

    public void setOfficerName(String officerName) {
        this.officerName = officerName;
    }

    public List<DocumentDto> getAttachedDocuments() {
        return attachedDocuments;
    }

    public void setAttachedDocuments(List<DocumentDto> attachedDocuments) {
        this.attachedDocuments = attachedDocuments;
    }

    /**
     * Inner DTO representing individual attached documents for the report detail band.
     */
    public static class DocumentDto {
        private String documentCd;
        private String documentDesc;

        public DocumentDto() {}

        public DocumentDto(String documentCd, String documentDesc) {
            this.documentCd = documentCd;
            this.documentDesc = documentDesc;
        }

        public String getDocumentCd() {
            return documentCd;
        }

        public void setDocumentCd(String documentCd) {
            this.documentCd = documentCd;
        }

        public String getDocumentDesc() {
            return documentDesc;
        }

        public void setDocumentDesc(String documentDesc) {
            this.documentDesc = documentDesc;
        }
    }
}