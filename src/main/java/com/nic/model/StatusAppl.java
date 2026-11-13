package com.nic.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "m_status_appl")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatusAppl {

    @Id
    @Column(name = "Status_code")
    private Integer statusCode;

    @Column(name = "Status_description")
    private String statusDescription;

    @Column(name = "mydesc")
    private String mydesc;
}