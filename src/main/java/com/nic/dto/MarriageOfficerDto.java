
package com.nic.dto;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MarriageOfficerDto {

    private String officerCode;
    private String officerName;
    private String desigCode;
    private String currentYn;
    private LocalDate mdate;
    private LocalTime mtime;
    private String muser;
    private String department;
    private String samCentreCd;
    private Integer priority;
    private LocalDate fromDate;
    private LocalDate toDate;
    private Integer appRecvd;
    private Integer appDisposed;
    private Integer appRejected;
    private Integer pendingDueDateCross;
    private Integer pendingDueDateNotCross;
}
