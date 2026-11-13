package com.nic.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "m_officer", schema = "dbo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MarriageOfficer {

    @Id
    @Column(name = "officer_code")
    private String officerCode;

    @Column(name = "Officer_name")
    private String officerName;

    @Column(name = "desig_code")
    private String desigCode;

    @Column(name = "current_yn")
    private String currentYn;

    @Column(name = "mdate")
    private LocalDate mdate;

    @Column(name = "mtime")
    private LocalTime mtime;

    @Column(name = "muser")
    private String muser;

    @Column(name = "DEPARTMENT")
    private String department;

    @Column(name = "sam_centre_cd")
    private String samCentreCd;

    @Column(name = "priority")
    private Integer priority;

    @Column(name = "from_date")
    private LocalDate fromDate;

    @Column(name = "to_date")
    private LocalDate toDate;

    @Column(name = "app_recvd")
    private Integer appRecvd;

    @Column(name = "app_disposed")
    private Integer appDisposed;

    @Column(name = "app_rejected")
    private Integer appRejected;

    @Column(name = "pending_due_date_cross")
    private Integer pendingDueDateCross;

    @Column(name = "pending_due_date_not_cross")
    private Integer pendingDueDateNotCross;
}