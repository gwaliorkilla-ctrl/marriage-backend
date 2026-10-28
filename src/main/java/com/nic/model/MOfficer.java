package com.nic.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "m_officer", schema = "dbo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MOfficer {

    @Id
    @Column(name = "officer_code", length = 50, nullable = false)
    private String officerCode;

    @Column(name = "Officer_name", length = 150)
    private String officerName;

    @Column(name = "desig_code", length = 50)
    private String desigCode;

    @Column(name = "current_yn", length = 1)
    private String currentYn;

    @Column(name = "mdate")
    private LocalDate mdate;

    @Column(name = "mtime")
    private LocalTime mtime;

    @Column(name = "muser", length = 50)
    private String muser;

    @Column(name = "DEPARTMENT", length = 100)
    private String department;

    @Column(name = "sam_centre_cd", length = 50)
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