package com.nic.model;

import jakarta.persistence.*; // Use javax.persistence.* if you are on Spring Boot 2.x
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "m_police_station")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MPoliceStation {

    @Id
    @Column(name = "ps_code", nullable = false)
    private Integer psCode;

    @Column(name = "statecd", length = 4)
    private String statecd;

    @Column(name = "distcd", length = 4)
    private String distcd;

    @Column(name = "pscd", length = 4)
    private String pscd;

    @Column(name = "ps_na", length = 30)
    private String psNa;

    @Column(name = "ps_hindi", length = 40)
    private String psHindi;

    @Column(name = "OIC_1")
    private Integer oic1;

    @Column(name = "OIC_2")
    private Integer oic2;

    @Column(name = "OIC_3")
    private Integer oic3;

    @Column(name = "mdate")
    private LocalDateTime mdate;

    @Column(name = "mtime")
    private LocalDateTime mtime;

    @Column(name = "muser", length = 50)
    private String muser;

    @Column(name = "from_date")
    private LocalDateTime fromDate;

    @Column(name = "to_date")
    private LocalDateTime toDate;

    @Column(name = "app_recvd")
    private Long appRecvd;

    @Column(name = "app_disposed")
    private Long appDisposed;

    @Column(name = "app_rejected")
    private Long appRejected;

    @Column(name = "pending_due_date_cross")
    private Long pendingDueDateCross;

    @Column(name = "pending_due_date_not_cross")
    private Long pendingDueDateNotCross;

    @Column(name = "sdm_desc", length = 50)
    private String sdmDesc;

    @Column(name = "sub_div_cd")
    private Integer subDivCd;
}