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
public class GroomInfo {

    @Column(name = "groom_name") private String name;
    @Column(name = "groom_fname") private String fname;
    @Column(name = "groom_dob") private LocalDate dob;
    @Column(name = "groom_age") private Integer age;
    @Column(name = "groom_religion") private String religion;
    @Column(name = "groom_caste") private String caste;
    @Column(name = "groom_occupation") private String occupation;
    @Column(name = "groom_nationality") private String nationality;
    @Column(name = "groom_pres_addr") private String presAddr;
    @Column(name = "groom_prmt_addr") private String prmtAddr;
    @Column(name = "groom_status") private Integer status; // smallint in DB
    @Column(name = "groom_rel") private String rel;
    @Column(name = "groom_edu") private String edu;
    @Column(name = "groom_age_ason_appl") private Integer ageAsonAppl;
    @Column(name = "groom_consent") private String consent;
    @Column(name = "groom_Marr_sno") private String marrSno;
    @Column(name = "groom_nochild") private Integer nochild;
    @Column(name = "groom_status1") private String status1;
    @Column(name = "groom_prmt_district") private String prmtDistrict;
    
    // Affidavit Details
    @Column(name = "groom_affidavit_name") private String affidavitName;
    @Column(name = "groom_affidavit_fname") private String affidavitFname;
    @Column(name = "groom_affidavit_dob") private LocalDate affidavitDob;
    @Column(name = "groom_affidavit_age") private Integer affidavitAge;
    @Column(name = "groom_affidavit_religion") private String affidavitReligion;
    @Column(name = "groom_affidavit_cast") private String affidavitCast;
    @Column(name = "groom_affidavit_occupation") private String affidavitOccupation;
    @Column(name = "groom_affidavit_pres_addr") private String affidavitPresAddr;
    @Column(name = "groom_affidavit_prmt_addr") private String affidavitPrmtAddr;
    
    // Verification Reports & Hindi Script
    @Column(name = "groom_sdo_report") private String sdoReport;
    @Column(name = "groom_sdo_rep_dt") private LocalDate sdoRepDt;
    @Column(name = "groom_sp_report") private String spReport;
    @Column(name = "groom_sp_rep_dt") private LocalDate spRepDt;
    @Column(name = "groom_fname_H") private String fnameH;
    @Column(name = "groom_prmt_addr_H") private String prmtAddrH;
}