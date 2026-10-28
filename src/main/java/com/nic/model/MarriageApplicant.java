package com.nic.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "tbl_marriage_applicant", schema = "dbo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MarriageApplicant {

    // General Application Details
    @EmbeddedId
    private MarriageApplicantId id;
    @Column(name = "certificate_code") private String certificateCode;
    @Column(name = "dom") private LocalDate dom;
    @Column(name = "pom") private String pom;
    @Column(name = "challan_no") private String challanNo;
    @Column(name = "challan_date") private LocalDate challanDate;
    @Column(name = "challan_amt") private Double challanAmt;
    @Column(name = "district_code") private String districtCode;
    @Column(name = "subdivision_cd") private String subdivisionCd;
    @Column(name = "sam_centre_cd") private String samCentreCd;

    // Embedded Sections
    @Embedded
    private GroomInfo groom = new GroomInfo();

    @Embedded
    private BrideInfo bride = new BrideInfo();

    @Embedded
    private PriestInfo priest = new PriestInfo();

    // Office Process & Workflow
    @Column(name = "marked_to_officer_code") private String markedToOfficerCode;
    @Column(name = "due_date") private LocalDate dueDate;
    @Column(name = "status") private String status;
    @Column(name = "dispatch_no") private String dispatchNo;
    @Column(name = "dispatch_date") private LocalDate dispatchDate;
    @Column(name = "issued_officer_code") private String issuedOfficerCode;
    @Column(name = "status_reason") private String statusReason;
    @Column(name = "appl_collection_date") private LocalDate applCollectionDate;
    @Column(name = "court_hearing_dt") private LocalDate courtHearingDt;

    // Official Documentation & Metadata
    @Column(name = "page_no") private String pageNo;
    @Column(name = "volume_no") private String volumeNo;
    @Column(name = "custom") private String custom;
    @Column(name = "press_rel_dt") private LocalDate pressRelDt;
    @Column(name = "amb_noc_dt") private LocalDate ambNocDt;
    @Column(name = "oth_dist_moff_dt") private LocalDate othDistMoffDt;
    @Column(name = "amb_noc_status") private String ambNocStatus;
    @Column(name = "oth_dist_moff_rep") private String othDistMoffRep;
    @Column(name = "placem") private String placem;

    // Audit Info
    @Column(name = "mdate") private LocalDate mdate;
    @Column(name = "mtime") private LocalTime mtime;
    @Column(name = "muser") private String muser;
}