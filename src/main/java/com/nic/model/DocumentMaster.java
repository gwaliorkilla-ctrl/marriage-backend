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
@Table(name = "m_document", schema = "dbo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DocumentMaster {

    @Id
    @Column(name = "document_code")
    private String documentCode;

    @Column(name = "Document_desc")
    private String documentDesc;

    @Column(name = "mdate")
    private LocalDate mdate;

    @Column(name = "mtime")
    private LocalTime mtime;

    @Column(name = "muser")
    private String muser;
}