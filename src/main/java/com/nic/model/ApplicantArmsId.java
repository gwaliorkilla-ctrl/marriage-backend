package com.nic.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApplicantArmsId implements Serializable {

    @Column(name = "comp_code", nullable = false)
    private Integer compCode;

    @Column(name = "date_of_application", nullable = false)
    private LocalDate dateOfApplication;
}