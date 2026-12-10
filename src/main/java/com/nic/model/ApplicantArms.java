package com.nic.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "tbl_applicant_arms", schema = "dbo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApplicantArms {

    @EmbeddedId
    private ApplicantArmsId id = new ApplicantArmsId();

    @Column(name = "certificate_code", nullable = false)
    private Integer certificateCode;

    @Column(name = "applicant_name", length = 50, nullable = false)
    private String applicantName;

    @Column(name = "applicant_fname", length = 50)
    private String applicantFname;

    @Column(name = "applicant_address", length = 100)
    private String applicantAddress;

    @Column(name = "sex_code", length = 1)
    private String sexCode;

    @Column(name = "village_code")
    private Integer villageCode;

    @Column(name = "Tehsil_code")
    private Integer tehsilCode;

    @Column(name = "district_code")
    private Integer districtCode;

    @Column(name = "marked_to_officer_code")
    private Integer markedToOfficerCode;

    @Column(name = "due_date")
    private LocalDate dueDate;

    @Column(name = "status")
    private Integer status;

    @Column(name = "dispatch_no", length = 50)
    private String dispatchNo;

    @Column(name = "dispatch_date")
    private LocalDate dispatchDate;

    @Column(name = "issued_officer_code")
    private Integer issuedOfficerCode;

    @Column(name = "status_reason", length = 255)
    private String statusReason;

    @Column(name = "appl_collection_date")
    private LocalDateTime applCollectionDate;

    @Column(name = "Caste", length = 3)
    private String caste;

    @Column(name = "caste_desc", length = 100)
    private String casteDesc;

    // Audit Info
    @Column(name = "mdate")
    private LocalDateTime mdate;

    @Column(name = "mtime")
    private LocalDateTime mtime;

    @Column(name = "muser", length = 50)
    private String muser;

    @Column(name = "ps_cd")
    private Integer psCd;

    // Out-of-work fields (kept in model without active logic)
    @Column(name = "challan_no", length = 30)
    private String challanNo;

    @Column(name = "challan_dt")
    private LocalDate challanDt;

    @Column(name = "challan_amount")
    private Integer challanAmount;

    @Column(name = "new_dispatch")
    private Integer newDispatch;

    @Column(name = "recommended", length = 100)
    private String recommended;

    @Column(name = "mwindow")
    private Integer mwindow;

    @Column(name = "flag_dupli", length = 1)
    private String flagDupli;

    @Column(name = "rev_year", length = 10)
    private String revYear;

    @Column(name = "receipt_no")
    private Integer receiptNo;

    @Column(name = "receipt_dt")
    private LocalDate receiptDt;

    @Column(name = "receipt_amount")
    private Integer receiptAmount;

    // Active Arms / Application Details
    @Column(name = "token_year")
    private Short tokenYear;

    @Column(name = "occupation", length = 50)
    private String occupation;

    @Column(name = "weapon", length = 50)
    private String weapon;

    @Column(name = "occupation_catg", length = 30)
    private String occupationCatg;

    @Column(name = "weapon_cd", length = 50)
    private String weaponCd;

    @Column(name = "SSP_flag")
    private Integer sspFlag;

    @Column(name = "SDO_flag")
    private Integer sdoFlag;

    @Column(name = "DM_flag")
    private Integer dmFlag;

    @Column(name = "Govt_flag")
    private Integer govtFlag;

    @Column(name = "TO_ADM_disp_no", length = 50)
    private String toAdmDispNo;

    @Column(name = "TO_ADM_disp_dt")
    private LocalDate toAdmDispDt;

    @Column(name = "sam_centre_cd")
    private Integer samCentreCd;

    @Column(name = "FROM_SSP_dt")
    private LocalDate fromSspDt;

    @Column(name = "SSP_flag_2")
    private Integer sspFlag2;

    @Column(name = "TO_ADM_disp_no_2", length = 50)
    private String toAdmDispNo2;

    @Column(name = "TO_ADM_disp_dt_2")
    private LocalDate toAdmDispDt2;

    @Column(name = "FROM_SSP_dt_2")
    private LocalDate fromSspDt2;

    @Column(name = "From_SSP_REF_2", length = 70)
    private String fromSspRef2;

    @Column(name = "Form_rcpt_no", length = 30)
    private String formRcptNo;

    @Column(name = "Form_rcpt_dt")
    private LocalDate formRcptDt;

    @Column(name = "disability_type")
    private Integer disabilityType;

    @Column(name = "remarks2", length = 50)
    private String remarks2;

    @Column(name = "Fileno_NDALALIS", length = 50)
    private String filenoNdalalis;

    // Out-of-work journey & license fields (kept in model without active logic)
    @Column(name = "journey_from_date")
    private LocalDate journeyFromDate;

    @Column(name = "journey_to_date")
    private LocalDate journeyToDate;

    @Column(name = "journey_from_place", length = 50)
    private String journeyFromPlace;

    @Column(name = "journey_to_place", length = 250)
    private String journeyToPlace;

    @Column(name = "Arms_license_no", length = 100)
    private String armsLicenseNo;

    @Column(name = "Arms_license_validity")
    private LocalDate armsLicenseValidity;

    @Column(name = "Ammunition_Qty", length = 50)
    private String ammunitionQty;

    @Column(name = "Arms_License_area", length = 10)
    private String armsLicenseArea;

    @Column(name = "armscd")
    private Integer armscd;

    @Column(name = "new_villcd")
    private Integer newVillcd;
}