package com.nic.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DocumentCategoryId implements Serializable {

    @Column(name = "certificate_code")
    private String certificateCode;

    @Column(name = "Document_code")
    private String documentCode;
}