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
@Table(name = "m_certificate", schema = "dbo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CertificateMaster {

    @Id
    @Column(name = "certificate_code")
    private String certificateCode;

    @Column(name = "certificate_desc")
    private String certificateDesc;

    @Column(name = "certificate_desc_E")
    private String certificateDescE;

    @Column(name = "disposal_days")
    private Integer disposalDays;

    @Column(name = "deptt_service_charge")
    private Double depttServiceCharge;

    @Column(name = "output_document")
    private String outputDocument;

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

    @Column(name = "no_appl_sold")
    private Integer noApplSold;

    // Audit and Metadata
    @Column(name = "mdate")
    private LocalDate mdate;

    @Column(name = "mtime")
    private LocalTime mtime;

    @Column(name = "muser")
    private String muser;
}