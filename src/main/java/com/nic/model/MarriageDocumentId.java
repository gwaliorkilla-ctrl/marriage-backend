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
public class MarriageDocumentId implements Serializable {

    @Column(name = "comp_cd")
    private Integer compCd;

    @Column(name = "date_of_application")
    private LocalDate dateOfApplication;

    @Column(name = "document_cd")
    private String documentCd;
}