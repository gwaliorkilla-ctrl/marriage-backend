package com.nic.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BrideInfo {

    @Column(name = "bride_name") private String name;
    @Column(name = "bride_fname") private String fname;
    @Column(name = "bride_dob") private LocalDate dob;
    @Column(name = "bride_age") private Integer age;
    @Column(name = "bride_religion") private String religion;
    @Column(name = "bride_caste") private String caste;
    @Column(name = "bride_nationality") private String nationality;
    @Column(name = "bride_occupation") private String occupation;
    @Column(name = "bride_pres_addr") private String presAddr;
    @Column(name = "bride_prmt_addr") private String prmtAddr;
    @Column(name = "bride_status") private String status; // nvarchar(50) in DB
    @Column(name = "bride_rel") private String rel;
    @Column(name = "bride_edu") private String edu;
    @Column(name = "bride_age_ason_appl") private Integer ageAsonAppl;
    @Column(name = "bride_name_new") private String nameNew;
    @Column(name = "bride_consent") private String consent;
    @Column(name = "bride_Marr_sno") private String marrSno;
    @Column(name = "bride_nochild") private Integer nochild;
    @Column(name = "bride_status1") private String status1;
    @Column(name = "bride_prmt_district") private String prmtDistrict;

    // Affidavit Details
    @Column(name = "bride_affidavit_name") private String affidavitName;
    @Column(name = "bride_affidavit_fname") private String affidavitFname;
    @Column(name = "bride_affidavit_dob") private LocalDate affidavitDob;
    @Column(name = "bride_affidavit_age") private Integer affidavitAge;
    @Column(name = "bride_affidavit_religion") private String affidavitReligion; // ntext in DB
    @Column(name = "bride_affidavit_cast") private String affidavitCast;
    @Column(name = "bride_affidavit_occupation") private String affidavitOccupation;
    @Column(name = "bride_affidavit_pres_addr") private String affidavitPresAddr;
    @Column(name = "bride_affidavit_prmt_addr") private String affidavitPrmtAddr;

    // Verification Reports & Hindi Script
    @Column(name = "bride_sdo_report") private String sdoReport;
    @Column(name = "bride_sdo_rep_dt") private LocalDate sdoRepDt;
    @Column(name = "bride_sp_report") private String spReport;
    @Column(name = "bride_sp_rep_dt") private LocalDate spRepDt;
    @Column(name = "bride_fname_H") private String fnameH;
    @Column(name = "bride_prmt_addr_H") private String prmtAddrH;
}