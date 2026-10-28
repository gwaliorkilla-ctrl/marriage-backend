package com.nic.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "tbl_documents_attached", schema = "dbo")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MarriageDocumentAttached {

    @EmbeddedId
    private MarriageDocumentId id;

    @Column(name = "certificate_cd")
    private String certificateCd;

    @Column(name = "sam_centre_cd")
    private String samCentreCd;
}